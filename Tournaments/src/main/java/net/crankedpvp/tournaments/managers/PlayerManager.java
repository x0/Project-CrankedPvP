package net.crankedpvp.tournaments.managers;

import net.crankedpvp.storageutils.StorageUtils;
import net.crankedpvp.storageutils.struct.NewSaveLoadManager;
import net.crankedpvp.tournaments.struct.TournamentPlayer;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.UUID;

public class PlayerManager extends NewSaveLoadManager<UUID, TournamentPlayer> {
    public PlayerManager(JavaPlugin plugin) {
        super(plugin, StorageUtils.getInstance().getGson(), "data/", TournamentPlayer.class);
    }

    @Override
    public String serialize(UUID uuid) {
        return uuid.toString();
    }

    @Override
    public UUID deserialize(String s) {
        return UUID.fromString(s);
    }

    public TournamentPlayer getTournamentPlayer(UUID uuid) {
        if (!containsKey(uuid)) {
            TournamentPlayer tournamentPlayer = new TournamentPlayer(uuid);
            addToCache(tournamentPlayer);
        }
        return getFromCache(uuid);
    }
}
