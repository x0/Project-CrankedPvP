package net.crankedpvp.bosses.struct;

import de.tr7zw.nbtapi.NBTItem;
import lombok.Getter;
import net.crankedpvp.bosses.events.BossDeathEvent;
import net.crankedpvp.bosses.events.BossSpawnEvent;
import net.crankedpvp.bosses.interfaces.Incrementable;
import net.crankedpvp.bosses.interfaces.LootTableLoot;
import net.crankedpvp.bosses.language.Language;
import net.crankedpvp.crankedcore.CrankedCore;
import net.crankedpvp.crankedcore.data.CrankedUser;
import net.crankedpvp.crankedutils.CrankedUtils;
import net.crankedpvp.crankedutils.utils.*;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.cratekeys.enums.CrateKeyType;
import net.crankedpvp.cratekeys.items.CrateKeyItem;
import net.crankedpvp.leaderboards.LeaderboardsAPI;
import net.crankedpvp.loottable.LootTableAPI;
import net.crankedpvp.loottable.struct.LootTableType;
import org.bukkit.*;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;


public abstract class Boss implements Listener {

    @Getter
    private final transient DamageHandler damageHandler;
    private final transient EnumMap<BossPhase, BossPhaseInfo> fightPhases;
    private transient BossPhase previousPhase;

    protected Boss() {
        this.damageHandler = CrankedUtils.instance.getDamageHandler();
        this.fightPhases = new EnumMap<>(BossPhase.class);
        this.fightPhases.put(BossPhase.PHASE_ONE, this.getPhaseOne());
        this.fightPhases.put(BossPhase.PHASE_TWO, this.getPhaseTwo());
        this.fightPhases.put(BossPhase.PHASE_THREE, this.getPhaseThree());
        this.previousPhase = BossPhase.PHASE_ONE;
    }

    public abstract String getName();

    public abstract String getBossDisplayName();

    public abstract String getSpawnEggName();

    public abstract BossGear getBossGear();

    public abstract List<String> getSpawnEggLore();

    public abstract BossAttributes getAttributes();

    public abstract Short getSpawnEggId();

    public abstract Sound getSpawnSound();

    public abstract Sound getDeathSound();

    public abstract List<PotionEffect> getEffects();

    public abstract EntityType getEntityType();

    public abstract boolean isBaby();

    public abstract LootTableType getLootTableType();

    public abstract int getRewardAmount();

    public abstract double getMaxHealth();

    public abstract boolean showDeathMessage();

    public abstract BossRewardSystem getBossRewardSystem();

    public abstract boolean showsInGui();

    protected abstract BossPhaseInfo getPhaseOne();

    protected abstract BossPhaseInfo getPhaseTwo();

    protected abstract BossPhaseInfo getPhaseThree();

    protected abstract void afterSpawn(LivingEntity livingEntity);

    public double chanceToGetReward() {
        return 1;
    }

    public void onIncomingDamage(EntityDamageByEntityEvent event, LivingEntity bossEntity, Player player) {
        BossPhaseInfo bossPhaseInfo = this.fightPhases.get(this.getBossPhase(bossEntity));
        BossPhase bossPhase = this.getBossPhase(bossEntity);

        if (this.previousPhase != bossPhase) {
            this.previousPhase = bossPhase;
            for (PotionEffect potionEffect : bossPhaseInfo.getPotionEffects()) {
                bossEntity.addPotionEffect(potionEffect);
            }
        }

        this.getDamageHandler().reduceDamage(bossPhaseInfo.getIncomingDamageDecrease(), event, this.getName());

        for (BossAbilities ability : bossPhaseInfo.getAbilities()) {
            ability.getAbilityInstance().procAbility(this, bossEntity, player);
        }
    }

    public void onOutgoingDamage(EntityDamageByEntityEvent event, LivingEntity bossEntity, Player player) {
        BossPhaseInfo bossPhaseInfo = this.fightPhases.get(this.getBossPhase(bossEntity));

        this.getDamageHandler().increaseDamage(bossPhaseInfo.getOutgoingDamageIncrease(), event, this.getName());
    }

    protected List<ItemStack> getLootForRarity(LootTableType lootTableType) {
        return LootTableAPI.getAllLootFromLootTable(lootTableType);
    }

    public String getID() {
        return this.getName().replace(" ", "").toLowerCase(Locale.ROOT);
    }


    public ItemStack getSpawnEgg() {
        ItemStack itemStack = new ItemBuilder(Material.MONSTER_EGG)
                .setDurability(this.getSpawnEggId())
                .setLore(this.getSpawnEggLore())
                .setName(this.getSpawnEggName())
                .colorize()
                .build();

        NBTItem nbtItem = new NBTItem(itemStack);
        nbtItem.setString("cosmicData", "boss-egg");
        nbtItem.setString("boss-type", this.getID());
        return nbtItem.getItem();
    }

    public LivingEntity spawnBoss(Location spawnLocation) {
        String[] disabledWorlds = new String[]{"world_outpost", "desert_world", "Desert", "world_routpost"};
        if(Arrays.stream(disabledWorlds).anyMatch(worldName -> worldName.equals(spawnLocation.getWorld().getName()))) {
            System.out.println("Disabling boss spawn of boss: " + this.getName() + " at " + LocationUtils.locationToFancy(spawnLocation) + " due to being a disabled world");
            return null;
        }
        LivingEntity boss = (LivingEntity) spawnLocation.getWorld().spawnEntity(spawnLocation, this.getEntityType());

        boss.setRemoveWhenFarAway(false);
        boss.setMaxHealth(this.getMaxHealth());
        boss.setHealth(this.getMaxHealth());
        boss.setCanPickupItems(false);
        boss.setCustomNameVisible(true);
        this.updateBossDisplayNameAndHealthDisplay(boss, getMaxHealth());
        if(this.getBossGear() != null) this.getBossGear().applyArmorToBoss(boss);

        if (this.getEffects() != null)
            this.getEffects().forEach(boss::addPotionEffect);

        if (this.getSpawnSound() != null)
            spawnLocation.getWorld().playSound(spawnLocation, this.getSpawnSound(), 1, 1);


        BossSpawnEvent bossSpawnEvent = new BossSpawnEvent(this, boss);
        Bukkit.getPluginManager().callEvent(bossSpawnEvent);

        this.afterSpawn(boss);
        return boss;
    }

    public void giveLootToPlayer(final Player player, final LootTableType lootTableType) {
        if (player == null) return;

        if (this instanceof LootTableLoot) {
            for(int i = 0; i < this.getRewardAmount(); i++) {
                if (Math.random() < chanceToGetReward()) {
                    final ItemStack itemStack = LootTableAPI.getRandomLootItem(lootTableType);
                    PlayerUtils.giveOrDropProtectedItem(player, itemStack, 5);
                }
            }
            return;
        }

        for(int i = 0; i < this.getRewardAmount(); i++) {
            if (Math.random() < chanceToGetReward()) {
                PlayerUtils.giveOrDropProtectedItem(player, CrateKeyItem.getItem(CrateKeyType.valueOf(lootTableType.name())), 5);
                player.getLocation().getWorld().playSound(player.getLocation(), this.getDeathSound(), 1, 1);
            }
        }
    }

    public void updateBossDisplayNameAndHealthDisplay(LivingEntity entity, double entityHealth) {
        entity.setCustomName(CC.translate(this.getBossDisplayName().replace("{health}", this.getHealthString(entity, entityHealth))));
    }

    public void updateBossDisplayNameAndHealthDisplay(LivingEntity entity) {
        entity.setCustomName(CC.translate(this.getBossDisplayName().replace("{health}", this.getHealthString(entity, entity.getHealth()))));
    }

    public BossPhase getBossPhase(LivingEntity entity) {
        double entityHealth = entity.getHealth();
        double entityMaxHealth = entity.getMaxHealth();
        return entityHealth > entityMaxHealth / 2 ? BossPhase.PHASE_ONE : entityHealth > entityMaxHealth / 4 ? BossPhase.PHASE_TWO : BossPhase.PHASE_THREE;
    }

    private String getHealthString(LivingEntity entity, double entityHealth) {
        double entityMaxHealth = this.getMaxHealth();
        ChatColor color = entityHealth > entityMaxHealth / 2 ? ChatColor.GREEN : entityHealth > entityMaxHealth / 4 ? ChatColor.GOLD : ChatColor.RED;
        return color + "" + (int) entityHealth + "&8/&a" + (int) entityMaxHealth + "&r";
    }

    public void handleBossDeath(BossDeathEvent event, BossInfo bossInfo) {
        if(event.getBoss() instanceof Incrementable) {
            if(event.getKiller() != null)
                LeaderboardsAPI.getPlayerStats(event.getKiller().getUniqueId()).incrementBossKills();
        }
        switch (this.getBossRewardSystem()) {
            case GIVE_TO_TOP_PLAYER:
                if (this.showDeathMessage())
                    Language.BOSS_DAMAGE_TITLE.sendPlayers(this.getPlayersWhoReceiveBossDeathMessage(), s -> s.replace("{boss}", event.getBoss().getName()));

                if (bossInfo.getHighestDamage() != null)
                    this.giveRewardsToOnePlayer(event, bossInfo, 1, bossInfo.getHighestDamage());
                break;
            case GIVE_TO_TOP_3_PLAYERS:
                int i = 1;
                if (this.showDeathMessage())
                    Language.BOSS_DAMAGE_TITLE.sendPlayers(this.getPlayersWhoReceiveBossDeathMessage(), s -> s.replace("{boss}", event.getBoss().getName()));
                for (Player player : bossInfo.getTop3HighestDamage()) {
                    this.giveRewardsToOnePlayer(event, bossInfo, i, player);
                    i++;
                }
                break;
        }
    }

    private List<Player> getPlayersWhoReceiveBossDeathMessage() {
        return Bukkit.getOnlinePlayers().stream().filter(player -> {
            CrankedUser crankedUser = CrankedCore.getInstance().getCrankedUserManager().getCrankedUser(player.getUniqueId());
            return crankedUser.isBossDeathMessagesEnabled();
        }).collect(Collectors.toList());
    }

    private void giveRewardsToOnePlayer(BossDeathEvent event, BossInfo bossInfo, int rank, Player player) {
        event.getBoss().giveLootToPlayer(event.getKiller(), event.getBoss().getLootTableType());
        double damage = ( bossInfo.getDamageDealtByPlayer(player) / event.getEntity().getMaxHealth()) * 100;

        if (!this.showDeathMessage()) return;
        Language.BOSS_DAMAGE_LINE.sendPlayers(getPlayersWhoReceiveBossDeathMessage(), s -> s.replace("{rank}", String.valueOf(rank)).replace("{player}", player.getName()).replace("{damage}", NumberUtils.formatMoney(damage)));
    }

    public Set<BossAbility> getBossAbilities() {
        Set<BossAbilities> bossAbilities = new HashSet<>();
            Stream.of(this.getPhaseOne().getAbilities(), this.getPhaseTwo().getAbilities(), this.getPhaseThree().getAbilities())
            .forEach(bossAbilities::addAll);

        return bossAbilities.stream().map(BossAbilities::getAbilityInstance).collect(Collectors.toSet());
    }
}
