package net.crankedpvp.tournaments.managers;

import net.crankedpvp.storageutils.StorageUtils;
import net.crankedpvp.storageutils.struct.NewSaveLoadManager;
import net.crankedpvp.tournaments.struct.TournamentArena;
import org.bukkit.plugin.java.JavaPlugin;

public class ArenaManager extends NewSaveLoadManager<String, TournamentArena> {
    public ArenaManager(JavaPlugin plugin) {
        super(plugin, StorageUtils.getInstance().getGson(), "arenas", TournamentArena.class);
    }

    @Override
    public String serialize(String string) {
        return string;
    }

    @Override
    public String deserialize(String string) {
        return string;
    }

}