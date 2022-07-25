package net.crankedpvp.crankedcore.data;

import com.google.gson.Gson;
import lombok.Getter;
import net.crankedpvp.storageutils.StorageUtils;
import net.crankedpvp.storageutils.utils.SaveLoadManager;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.UUID;

@Getter
public class CrankedUserManager extends SaveLoadManager<CrankedUser> {
    public CrankedUserManager(JavaPlugin plugin) {
        super(plugin, StorageUtils.getInstance().getGson(), "/data", CrankedUser.class);
    }

    public CrankedUser getCrankedUser(UUID uuid) {
        if (!containsKey(uuid.toString())) {
            CrankedUser crankedUser = new CrankedUser(uuid);
            addToCache(crankedUser);
        }
        return getFromCache(uuid.toString());
    }
}
