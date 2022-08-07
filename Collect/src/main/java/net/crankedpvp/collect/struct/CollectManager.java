package net.crankedpvp.collect.struct;


import com.google.gson.Gson;
import net.crankedpvp.storageutils.StorageUtils;
import net.crankedpvp.storageutils.utils.SaveLoadManager;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.UUID;

public class CollectManager extends SaveLoadManager<PlayerCollect> {


    public CollectManager(JavaPlugin plugin) {
        super(plugin, StorageUtils.getInstance().getGson(), "data/", PlayerCollect.class);
    }

    public void removeCategoryFromCache(String key, CollectCategory category) {
        getFromCache(key).getCategories().remove(category);
    }

    public PlayerCollect getOrCreate(String key) {
        if (getFromCache(key) == null) {
            addToCache(new PlayerCollect(UUID.fromString(key)));
        }
        return getFromCache(key);
    }
}
