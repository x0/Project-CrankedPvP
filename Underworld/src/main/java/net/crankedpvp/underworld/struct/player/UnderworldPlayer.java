package net.crankedpvp.underworld.struct.player;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.crankedenchants.CrankedEnchantsAPI;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedutils.CrankedUtils;
import net.crankedpvp.crankedutils.utils.*;
import net.crankedpvp.storageutils.gson.annotations.JsonAdapter;
import net.crankedpvp.storageutils.struct.NewKeyToSave;
import net.crankedpvp.underworld.UnderworldPlugin;
import net.crankedpvp.underworld.eventmanager.calculator.EventCalculator;
import net.crankedpvp.underworld.eventmanager.manager.GlobalEventManager;
import net.crankedpvp.underworld.eventmanager.struct.EventType;
import net.crankedpvp.underworld.struct.config.ConfigManager;
import net.crankedpvp.underworld.struct.events.UnderworldPlayerLevelUpEvent;
import net.crankedpvp.underworld.struct.items.HealingGemBuilder;
import net.crankedpvp.underworld.struct.levels.UnderworldLevel;
import net.crankedpvp.underworld.struct.levels.UnderworldLevelManager;
import net.crankedpvp.underworld.struct.typeadapters.UnderworldPlayerGearSerializer;
import net.crankedpvp.underworld.struct.wavespawner.WaveSpawnerTier;
import net.crankedpvp.underworld.tasks.UnderworldWarpTask;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

@Getter
@Setter
public class UnderworldPlayer implements NewKeyToSave<UUID> {

    public static final long BAN_LENGTH_IN_MS = 1;

    @Getter(AccessLevel.PRIVATE)
    @Setter(AccessLevel.PRIVATE)
    private UUID uuid;
    private int level;
    private double exp;
    private WaveSpawnerTier waveSpawnerTier;
    private int mobsKilled;
    private int essence;
    private int healingGemLevel;

    @JsonAdapter(UnderworldPlayerGearSerializer.class)
    private UnderworldPlayerGear gear;

    @Getter(AccessLevel.PRIVATE)
    @Setter(AccessLevel.PRIVATE)
    private long banTime;

    private Set<Integer> notClaimedRewards;

    public UnderworldPlayer(UUID uuid) {
        this.notClaimedRewards = new HashSet<>();
        this.uuid = uuid;
        this.level = 1;
        this.exp = 0.0;
        this.waveSpawnerTier = WaveSpawnerTier.TIER_I;
        this.mobsKilled = 0;
        this.healingGemLevel = 0;

        this.gear = new UnderworldPlayerGear();
        this.resetBanTime();
    }

    public void warpToTheUnderworld(Location location) {
        if (CooldownUtils.isCooldownActive(this.getPlayer(), UnderworldWarpCooldown.COOLDOWN_NAME)) {
            this.getPlayer().sendMessage(CC.translate("&c&lUnderworld &8➥ &7You already have an active teleportation request."));
            return;
        }

        if (this.isBannedFromUnderworld()) {
            this.getPlayer().sendMessage(CC.translate("&c&lUnderworld &8➥ &7You are &cbanned&7 from the Underworld for another &c" + this.getFormatedBanTimeLeft() + "&7."));
            return;
        }

        if (this.getPlayer().hasPermission("underworld.admin")) {
            this.getPlayer().sendMessage(CC.translate("&c&lUnderworld &8➥ &7You were warped instantly because you have the \"cranked.admin\" permission."));
            this.getPlayer().teleport(location);
            UnderworldPlugin.getInstance().getGlobalEventManager().sendAllEventsMessage(Collections.singletonList(this.getPlayer()));
            this.giveGear();
            return;
        }

        if (!InventoryUtils.isEmptyInventory(this.getPlayer())) {
            this.getPlayer().sendMessage(CC.translate("&c&lUnderworld &8➥ &7Pending teleportation request &ccancelled&7, You need an &cempty&7 inventory to warp to the underworld."));
            CooldownUtils.removeCooldown(this.getPlayer(), UnderworldWarpCooldown.COOLDOWN_NAME);
            return;
        }

        new UnderworldWarpTask(this.getPlayer(), this, location).runTaskTimer(UnderworldPlugin.getInstance(), 0L, 20L);
    }

    public int giveRandomAmountOfEssence() {
        int amount = this.getWaveSpawnerTier().ordinal() + 1;
        double random = ThreadLocalRandom.current().nextInt(amount * 5, amount * 8);
        GlobalEventManager eventManager = UnderworldPlugin.getInstance().getGlobalEventManager();
        if(eventManager.isActive(EventType.ESSENCE)) random = random * eventManager.getMultiplier(EventType.ESSENCE);
        int rounded = (int)random;
        this.addEssence(rounded);
        return rounded;
    }

    public int giveRandomAmountOfEssence(Player player) {
        int amount = this.getWaveSpawnerTier().ordinal() + 1;
        double random = ThreadLocalRandom.current().nextInt(amount * 5, amount * 8);
        random = random * EventCalculator.getInstance().getExtraEssenceFor(player);
        int rounded = (int)random;
        this.addEssence(rounded);
        return rounded;
    }

    public HealingGemBuilder getHealingGem() {
        return new HealingGemBuilder(this.getHealingGemLevel());
    }

    public void addEssence(int amount) {
        this.essence = this.essence + amount;
    }


    public void removeEssence(int amount) {
        this.essence = this.essence - amount;
    }

    public boolean hasEnoughEssence(int price) {
        return this.essence >= price;
    }

    public int getMissingAmountOfEssence(int price) {
        if (hasEnoughEssence(price)) return 0;
        return price - this.essence;
    }

    public void incrementHealingGemLevel() {
        this.healingGemLevel++;
    }

    public Player getPlayer() {
        return Bukkit.getPlayer(uuid);
    }

    public boolean isBannedFromUnderworld() {
        return this.banTime + BAN_LENGTH_IN_MS > System.currentTimeMillis();
    }

    private long getBanTimeLeftInMs() {
        return this.banTime + BAN_LENGTH_IN_MS - System.currentTimeMillis();
    }

    public void resetBanTime() {
        this.banTime = 0;
    }

    public String getFormatedBanTimeLeft() {
        return TimeUtils.formatSeconds(this.getBanTimeLeftInMs() / 1000);
    }

    public void updateBanTime() {
        this.banTime = System.currentTimeMillis();
    }

    public boolean isRewardClaimed(int level) {
        return !this.notClaimedRewards.contains(level);
    }

    public void addRewardToClaim(int level) {
        this.notClaimedRewards.add(level);
    }

    public void claimReward(UnderworldLevel underworldLevel) {
        this.notClaimedRewards.remove(underworldLevel.getLevel());

        Player player = this.getPlayer();

        for (ItemStack itemStack : underworldLevel.getReward().getItemsOnClaim()) {
            PlayerUtils.giveOrDropProtectedItem(player, itemStack, 10);
        }

        for (String command : underworldLevel.getReward().getCommandsOnClaim()) {
            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), command.replace("{player}", player.getName()));
        }
    }

    public void removeGear() {
        this.getPlayer().getInventory().setItem(8, null);
        this.getPlayer().getInventory().setItem(0, null);
        this.getPlayer().getInventory().setArmorContents(new ItemStack[]{null, null, null, null});

        CrankedEnchantsAPI.clearEnchantsFromCache(this.getPlayer());
        PotionEffectUtils.clearPlayerEffects(this.getPlayer());
        CrankedUtils.getInstance().getPotionManager().getCrankedPotionPlayer(this.getPlayer().getUniqueId()).getPotionCacheMap().clear();


    }

    public void giveGear() {
        this.giveSword();
        this.giveGem();
        this.giveArmor();

        Bukkit.getScheduler().runTaskLater(UnderworldPlugin.getInstance(), () -> {
            PotionEffectUtils.bless(getPlayer());
        }, 1L);
    }

    public void giveGem() {
        this.getPlayer().getInventory().setItem(8, this.getHealingGem().build());
    }

    public void giveSword() {
        this.getPlayer().getInventory().setItem(0, this.getGear().getItem(this.getWaveSpawnerTier(), GearType.SWORD, Material.GOLD_SWORD).build());
    }

    public void giveArmor() {
        this.getPlayer().getInventory().setArmorContents(
                new ItemStack[]{
                        this.getGear().getItem(this.getWaveSpawnerTier(), GearType.BOOTS, Material.LEATHER_BOOTS).build(),
                        this.getGear().getItem(this.getWaveSpawnerTier(), GearType.LEGGINGS, Material.LEATHER_LEGGINGS).build(),
                        this.getGear().getItem(this.getWaveSpawnerTier(), GearType.CHESTPLATE, Material.LEATHER_CHESTPLATE).build(),
                        this.getGear().getItem(this.getWaveSpawnerTier(), GearType.HELMET, Material.LEATHER_HELMET).build()
                }
        );
        CrankedEnchantsAPI.reprocEnchants(this.getPlayer());
        Bukkit.getScheduler().runTaskLater(UnderworldPlugin.getInstance(), () -> PotionEffectUtils.bless(getPlayer()), 1L);
    }

    public boolean isInUnderworld() {
        return this.getPlayer().getWorld().getName().equals(UnderworldPlugin.UNDERWORLD_WORLD_NAME);
    }

    public void incrementLevel() {
        this.level++;
    }

    public int getNextLevel() {
        return this.level + 1;
    }

    public void addMobKill() {
        this.setMobsKilled(this.getMobsKilled() + 1);
    }


    public void updatePlayerExpAndLevel(UnderworldLevel underworldLevel, double exp) {
        if (this.getLevel() == 100) return;
        if (this.getLevel() == UnderworldPlugin.getInstance().getConfigManager().getConfig(ConfigManager.ConfigFile.SETTINGS).getInt("underworld.max-level")) return;
        double finalExp = this.getExp() + exp;
        double requiredExp = underworldLevel.getRequiredExp();

        if (finalExp >= requiredExp) {
            this.setExp(0);
            this.incrementLevel();

            UnderworldPlayerLevelUpEvent underworldPlayerLevelUpEvent = new UnderworldPlayerLevelUpEvent(this);
            Bukkit.getPluginManager().callEvent(underworldPlayerLevelUpEvent);
            UnderworldLevelManager underworldLevelManager = UnderworldPlugin.getInstance().getUnderworldLevelManager();

            if (underworldLevelManager.getFromCache(this.getLevel()).hasReward()) {
                this.addRewardToClaim(this.getLevel());
            }

            if (finalExp - requiredExp > 0) {
                this.updatePlayerExpAndLevel(underworldLevelManager.getFromCache(this.getNextLevel()), finalExp - requiredExp);
            }
            return;
        }

        this.setExp(finalExp);
    }

    @Override
    public UUID getKey() {
        return uuid;
    }

    @Override
    public void setKey(UUID uuid) {
        this.uuid = uuid;
    }
}
