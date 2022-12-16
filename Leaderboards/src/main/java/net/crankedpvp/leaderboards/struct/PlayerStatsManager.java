package net.crankedpvp.leaderboards.struct;

import net.crankedpvp.storageutils.StorageUtils;
import net.crankedpvp.storageutils.struct.NewSaveLoadManager;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.UUID;

public class PlayerStatsManager extends NewSaveLoadManager<UUID, PlayerStats> {

    public PlayerStatsManager(JavaPlugin plugin) {
        super(plugin, StorageUtils.getInstance().getGson(), "data/", PlayerStats.class);
    }

    @Override
    public String serialize(UUID uuid) {
        return uuid.toString();
    }

    @Override
    public UUID deserialize(String s) {
        return UUID.fromString(s);
    }

    public PlayerStats getPlayerStats(UUID uuid) {
        if (!containsKey(uuid)) {
            PlayerStats playerStats = new PlayerStats(uuid);
            addToCache(playerStats);
        }
        return getFromCache(uuid);
    }
}
