package net.crankedpvp.underworld.struct.player;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.crankedenchants.CrankedEnchantsAPI;
import net.crankedpvp.crankedenchants.struct.EnchantRegister;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.CooldownUtils;
import net.crankedpvp.crankedutils.utils.PlayerUtils;
import net.crankedpvp.crankedutils.utils.TimeUtils;
import net.crankedpvp.storageutils.gson.annotations.JsonAdapter;
import net.crankedpvp.storageutils.struct.NewKeyToSave;
import net.crankedpvp.underworld.UnderworldPlugin;
import net.crankedpvp.underworld.struct.levels.UnderworldLevel;
import net.crankedpvp.underworld.struct.typeadapters.UnderworldPlayerGearSerializer;
import net.crankedpvp.underworld.struct.wavespawner.WaveSpawnerTier;
import net.crankedpvp.underworld.tasks.UnderworldWarpTask;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
@Getter
@Setter
public class UnderworldPlayer implements NewKeyToSave<UUID> {

    public static final long BAN_LENGTH_IN_MS = 900000;

    @Getter(AccessLevel.PRIVATE)
    @Setter(AccessLevel.PRIVATE)
    private UUID uuid;
    private int level;
    private double exp;
    private WaveSpawnerTier waveSpawnerTier;
    private int mobsKilled;

    @JsonAdapter(UnderworldPlayerGearSerializer.class)
    private UnderworldPlayerGear gear;

    @Getter(AccessLevel.PRIVATE)
    @Setter(AccessLevel.PRIVATE)
    private long banTime;

    private Set<Integer> notClaimedRewards;

    public UnderworldPlayer(UUID uuid, int level, double exp, WaveSpawnerTier waveSpawnerTier, int mobsKilled, UnderworldPlayerGear gear) {
        this.notClaimedRewards = new HashSet<>();
        this.gear = gear;
        this.uuid = uuid;
        this.level = level;
        this.exp = exp;
        this.waveSpawnerTier = waveSpawnerTier;
        this.mobsKilled = mobsKilled;

        this.resetBanTime();
    }

    public void warpToTheUnderworld() {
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
            this.getPlayer().teleport(UnderworldPlugin.UNDERWORLD_SPAWN_LOCATION);

            UnderworldPlayer underworldPlayer = UnderworldPlugin.getInstance().getUnderworldPlayerManager().getOrCreate(this.getPlayer());

            underworldPlayer.getGear().getBoots().addEnchantment(EnchantRegister.getInstance().getEnchantmentFromID("gears"), 2);
            underworldPlayer.giveArmor();
            return;
        }

        new UnderworldWarpTask(this.getPlayer()).runTaskTimer(UnderworldPlugin.getInstance(), 0L, 20L);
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

    public void giveArmor() {
        this.getPlayer().getInventory().setArmorContents(
                new ItemStack[] {
                        this.getGear().getBoots().build(),
                        this.getGear().getLeggings().build(),
                        this.getGear().getChestplate().build(),
                        this.getGear().getHelmet().build(),
                }
        );
        CrankedEnchantsAPI.reprocEnchants(this.getPlayer());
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

    @Override
    public UUID getKey() {
        return uuid;
    }

    @Override
    public void setKey(UUID uuid) {
        this.uuid = uuid;
    }

    private void initArmor() {

    }
}
