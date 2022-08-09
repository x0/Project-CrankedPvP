package net.crankedpvp.itemfilter.data;

import lombok.Getter;
import net.crankedpvp.storageutils.StorageUtils;
import net.crankedpvp.storageutils.utils.SaveLoadManager;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.UUID;

@Getter
public class FilterManager extends SaveLoadManager<FilterUser> {
    public FilterManager(JavaPlugin plugin) {
        super(plugin, StorageUtils.getInstance().getGson(), "/data", FilterUser.class);
    }

    public FilterUser getFilterUser(UUID uuid) {
        if (!containsKey(uuid.toString())) {
            FilterUser filterUser = new FilterUser(uuid);
            addToCache(filterUser);
        }
        return getFromCache(uuid.toString());
    }
}
