package net.crankedpvp.bosses.struct;

import de.tr7zw.nbtapi.NBTItem;
import lombok.Getter;
import net.crankedpvp.bosses.bosses.Cranker;
import net.crankedpvp.bosses.bosses.KingSlime;
import net.crankedpvp.bosses.bosses.Slimicle;
import net.crankedpvp.bosses.events.BossDeathEvent;
import net.crankedpvp.bosses.events.BossSpawnEvent;
import net.crankedpvp.bosses.language.Language;
import net.crankedpvp.crankedutils.CrankedUtils;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.DamageHandler;
import net.crankedpvp.crankedutils.utils.NumberUtils;
import net.crankedpvp.crankedutils.utils.PlayerUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.cratekeys.CrankedCrateKeysAPI;
import net.crankedpvp.cratekeys.CrankedCrateKeysPlugin;
import net.crankedpvp.cratekeys.enums.CrateType;
import net.minecraft.server.v1_8_R3.EntityCreature;
import net.minecraft.server.v1_8_R3.GenericAttributes;
import org.bukkit.*;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftCreature;
import org.bukkit.entity.*;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;

import java.util.*;
import java.util.logging.Level;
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

    public abstract CrateType getCrateType();

    public abstract int getRewardAmount();

    public abstract double getMaxHealth();

    public abstract boolean showDeathMessage();

    public abstract BossRewardSystem getBossRewardSystem();

    protected abstract BossPhaseInfo getPhaseOne();

    protected abstract BossPhaseInfo getPhaseTwo();

    protected abstract BossPhaseInfo getPhaseThree();

    protected abstract void afterSpawn(LivingEntity livingEntity);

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
        this.updateBossDisplayNameAndHealthDisplay(bossEntity);

        for (BossAbilities ability : bossPhaseInfo.getAbilities()) {
            ability.getAbilityInstance().procAbility(this, bossEntity, player);
        }
    }

    public void onOutgoingDamage(EntityDamageByEntityEvent event, LivingEntity bossEntity, Player player) {
        BossPhaseInfo bossPhaseInfo = this.fightPhases.get(this.getBossPhase(bossEntity));

        this.getDamageHandler().increaseDamage(bossPhaseInfo.getOutgoingDamageIncrease(), event, this.getName());
    }

    protected List<ItemStack> getLootForRarity(CrateType crateType) {
        return CrankedCrateKeysAPI.getListItems(crateType);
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
        LivingEntity boss = (LivingEntity) spawnLocation.getWorld().spawnEntity(spawnLocation, this.getEntityType());
        if(boss instanceof PigZombie && this.isBaby()) ((PigZombie)boss).setBaby(true);
        if(boss instanceof Slime) {
            if(this instanceof KingSlime) ((Slime)boss).setSize(8);
            if(this instanceof Slimicle) ((Slime)boss).setSize(4);
        }
        if(this instanceof Cranker) ((Skeleton) boss).setSkeletonType(Skeleton.SkeletonType.WITHER);
        if(boss instanceof Wolf) ((Wolf) boss).setAngry(true);
        boss.setRemoveWhenFarAway(false);
        boss.setMaxHealth(this.getMaxHealth());
        boss.setHealth(this.getMaxHealth());
        boss.setCanPickupItems(false);
        boss.setCustomNameVisible(true);
        this.updateBossDisplayNameAndHealthDisplay(boss);
        if(this.getBossGear() != null) this.getBossGear().applyArmorToBoss(boss);

        if (this.getEffects() != null)
            this.getEffects().forEach(boss::addPotionEffect);

        Bukkit.getLogger().log(Level.INFO, "spawning boss " + this.getID() + " at location: " + spawnLocation);

        if (this.getSpawnSound() != null)
            spawnLocation.getWorld().playSound(spawnLocation, this.getSpawnSound(), 1, 1);


        BossSpawnEvent bossSpawnEvent = new BossSpawnEvent(this, boss);
        Bukkit.getPluginManager().callEvent(bossSpawnEvent);

        this.afterSpawn(boss);
        return boss;
    }




    public void giveLootToPlayer(Player player) {
        final ItemStack itemStack = CrankedCrateKeysAPI.getRandomItem(CrankedCrateKeysPlugin.getInstance().getCrateLootManager().getCachedCrateLoot().get(CrateType.RARE));
        PlayerUtils.giveOrDropProtectedItem(player, itemStack, 5);
        player.getLocation().getWorld().playSound(player.getLocation(), this.getDeathSound(), 1, 1);
    }

    public void updateBossDisplayNameAndHealthDisplay(LivingEntity entity) {
        entity.setCustomName(CC.translate(this.getBossDisplayName().replace("{health}", this.getHealthString(entity))));
    }

    public BossPhase getBossPhase(LivingEntity entity) {
        double entityHealth = entity.getHealth();
        double entityMaxHealth = entity.getMaxHealth();
        return entityHealth > entityMaxHealth / 2 ? BossPhase.PHASE_ONE : entityHealth > entityMaxHealth / 4 ? BossPhase.PHASE_TWO : BossPhase.PHASE_THREE;
    }

    private String getHealthString(LivingEntity entity) {
        double entityHealth = entity.getHealth();
        double entityMaxHealth = this.getMaxHealth();
        ChatColor color = entityHealth > entityMaxHealth / 2 ? ChatColor.GREEN : entityHealth > entityMaxHealth / 4 ? ChatColor.GOLD : ChatColor.RED;
        return color + "" + (int) entityHealth + "&8/&a" + (int) entityMaxHealth + "&r";
    }

    //TODO: get players who want to receive the message
    public void handleBossDeath(BossDeathEvent event, BossInfo bossInfo) {

        switch (this.getBossRewardSystem()) {
            case GIVE_TO_TOP_PLAYER:
                if (this.showDeathMessage())
                    Language.BOSS_DAMAGE_TITLE.sendPlayers(Bukkit.getOnlinePlayers(), s -> s.replace("{boss}", event.getBoss().getName()));
                this.giveRewardsToOnePlayer(event, bossInfo, 1, bossInfo.getHighestDamage());
                break;
            case GIVE_TO_TOP_3_PLAYERS:
                int i = 1;
                if (this.showDeathMessage())
                    Language.BOSS_DAMAGE_TITLE.sendPlayers(Bukkit.getOnlinePlayers(), s -> s.replace("{boss}", event.getBoss().getName()));
                for (Player player : bossInfo.getTop3HighestDamage()) {
                    this.giveRewardsToOnePlayer(event, bossInfo, i, player);
                    System.out.println(player.getName() + " damage: " + (int) bossInfo.getDamageDealtByPlayer(player));
                    i++;
                }
                break;
        }


    }

    private void giveRewardsToOnePlayer(BossDeathEvent event, BossInfo bossInfo, int rank, Player player) {
        //event.getBoss().giveLootToPlayer(event.getKiller());
        double damage = ( bossInfo.getDamageDealtByPlayer(player) / event.getEntity().getMaxHealth()) * 100;

        if (!this.showDeathMessage()) return;
        Language.BOSS_DAMAGE_LINE.sendPlayers(Bukkit.getOnlinePlayers(), s -> s.replace("{rank}", String.valueOf(rank)).replace("{player}", player.getName()).replace("{damage}", NumberUtils.formatMoney(damage)));
    }

    public Set<BossAbility> getBossAbilities() {
        Set<BossAbilities> bossAbilities = new HashSet<>();
            Stream.of(this.getPhaseOne().getAbilities(), this.getPhaseTwo().getAbilities(), this.getPhaseThree().getAbilities())
            .forEach(bossAbilities::addAll);

        return bossAbilities.stream().map(BossAbilities::getAbilityInstance).collect(Collectors.toSet());
    }
}
