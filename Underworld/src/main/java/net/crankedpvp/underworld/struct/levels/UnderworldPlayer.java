package net.crankedpvp.underworld.struct.levels;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.storageutils.struct.NewKeyToSave;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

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

    private Set<Integer> notClaimedRewards;

    public UnderworldPlayer(UUID uuid, int level, double exp) {
        this.notClaimedRewards = new HashSet<>();
        this.uuid = uuid;
        this.level = level;
        this.exp = exp;
    }

    public Player getPlayer() {
        return Bukkit.getPlayer(uuid);
    }

    public boolean isRewardClaimed(int level) {
        return notClaimedRewards.contains(level);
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
