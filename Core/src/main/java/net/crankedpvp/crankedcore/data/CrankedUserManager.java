package net.crankedpvp.crankedcore.data;

import lombok.Getter;
import net.crankedpvp.crankedcore.CrankedCore;
import net.crankedpvp.storageutils.StorageUtils;
import net.crankedpvp.storageutils.utils.SaveLoadManager;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.UUID;

@Getter
public class CrankedUserManager extends SaveLoadManager<CrankedUser> {

    public CrankedUserManager(CrankedCore plugin) {
        super(plugin, plugin.getGson(), "/data", CrankedUser.class);
    }

    public CrankedUser getCrankedUser(UUID uuid) {
        if (!containsKey(uuid.toString())) {
            CrankedUser crankedUser = new CrankedUser(uuid);
            addToCache(crankedUser);
        }
        return getFromCache(uuid.toString());
    }
}
