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

    @Getter(AccessLevel.PRIVATE)
    @Setter(AccessLevel.PRIVATE)
    private UUID uuid;
    private int level;
    private double exp;
    private WaveSpawnerTier waveSpawnerTier;
    private int mobsKilled;

    private Set<Integer> notClaimedRewards;

    public UnderworldPlayer(UUID uuid, int level, double exp, WaveSpawnerTier waveSpawnerTier, int mobsKilled) {
        this.notClaimedRewards = new HashSet<>();
        this.uuid = uuid;
        this.level = level;
        this.exp = exp;
        this.waveSpawnerTier = waveSpawnerTier;
        this.mobsKilled = mobsKilled;
    }

    public Player getPlayer() {
        return Bukkit.getPlayer(uuid);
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
