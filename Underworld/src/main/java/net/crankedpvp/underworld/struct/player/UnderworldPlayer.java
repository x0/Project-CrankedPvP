package net.crankedpvp.underworld.struct.player;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.crankedutils.utils.PlayerUtils;
import net.crankedpvp.storageutils.struct.NewKeyToSave;
import net.crankedpvp.underworld.struct.levels.UnderworldLevel;
import net.crankedpvp.underworld.struct.wavespawner.WaveSpawnerTier;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
@Getter
@Setter
public class UnderworldPlayer implements NewKeyToSave<UUID> {

    private static final long BAN_LENGTH_IN_MS = 900000;

    @Getter(AccessLevel.PRIVATE)
    @Setter(AccessLevel.PRIVATE)
    private UUID uuid;
    private int level;
    private double exp;
    private WaveSpawnerTier waveSpawnerTier;
    private int mobsKilled;

    @Getter(AccessLevel.PRIVATE)
    @Setter(AccessLevel.PRIVATE)
    private long banTime;

    private Set<Integer> notClaimedRewards;

    public UnderworldPlayer(UUID uuid, int level, double exp, WaveSpawnerTier waveSpawnerTier, int mobsKilled) {
        this.notClaimedRewards = new HashSet<>();
        this.uuid = uuid;
        this.level = level;
        this.exp = exp;
        this.waveSpawnerTier = waveSpawnerTier;
        this.mobsKilled = mobsKilled;
        this.banTime = 0;
    }

    public Player getPlayer() {
        return Bukkit.getPlayer(uuid);
    }

    public boolean isBannedFromUnderworld() {
        return this.banTime + BAN_LENGTH_IN_MS > System.currentTimeMillis();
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
}
