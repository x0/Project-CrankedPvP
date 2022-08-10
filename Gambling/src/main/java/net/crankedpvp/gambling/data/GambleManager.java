package net.crankedpvp.gambling.data;

import com.google.gson.Gson;
import net.crankedpvp.gambling.GamblingPlugin;
import net.crankedpvp.storageutils.StorageUtils;
import net.crankedpvp.storageutils.utils.SaveLoadManager;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.UUID;

public class GambleManager extends SaveLoadManager<GambleUser> {
    public GambleManager(GamblingPlugin plugin) {
        super(plugin, StorageUtils.getInstance().getGson(), "data/", GambleUser.class);
    }

    public GambleUser getGambleUser(UUID uuid) {
        if (!containsKey(uuid.toString())) {
            GambleUser gambleUser = new GambleUser(uuid);
            addToCache(gambleUser);
        }
        return getFromCache(uuid.toString());
    }
}
