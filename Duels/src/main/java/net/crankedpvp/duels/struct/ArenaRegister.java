package net.crankedpvp.duels.struct;

import net.crankedpvp.storageutils.StorageUtils;
import net.crankedpvp.storageutils.struct.NewSaveLoadManager;
import org.bukkit.plugin.java.JavaPlugin;

public class ArenaRegister extends NewSaveLoadManager<String, DuelArena> {
    public ArenaRegister(JavaPlugin plugin) {
        super(plugin, StorageUtils.getInstance().getGson(), "arenas", DuelArena.class);
    }

    @Override
    public String serialize(String string) {
        return string;
    }

    @Override
    public String deserialize(String string) {
        return string;
    }

    /*
    private DuelsPlugin plugin;

    @Getter
    private List<DuelArena> duelArenas;
    public ArenaRegister(DuelsPlugin plugin) {
        this.plugin = plugin;
        this.duelArenas = new ArrayList<>();
    }

     */


}
