package net.astropvp.loottable.data;

import com.google.gson.Gson;
import net.astropvp.loottable.LootTablePlugin;
import net.astropvp.loottable.struct.LootTableType;
import net.crankedpvp.storageutils.StorageUtils;
import net.crankedpvp.storageutils.utils.SaveLoadManager;
import org.bukkit.plugin.java.JavaPlugin;

public class LootTableManager extends SaveLoadManager<LootTable> {
    public LootTableManager(LootTablePlugin plugin) {
        super(plugin, StorageUtils.getInstance().getGson(), "/data", LootTable.class);
    }

    public LootTable getLootTable(LootTableType lootTableType) {
        if (!containsKey(lootTableType.name())) {
            LootTable lootTable = new LootTable(lootTableType);
            addToCache(lootTable);
        }
        return getFromCache(lootTableType.name());

    }
}
