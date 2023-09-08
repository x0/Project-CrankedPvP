package net.crankedpvp.revive.managers;

import lombok.Getter;
import net.crankedpvp.revive.CrankedRevivePlugin;
import net.crankedpvp.revive.data.ReviveLog;
import net.crankedpvp.revive.data.ReviveUser;
import net.crankedpvp.shards.ShardsPlugin;
import net.crankedpvp.shards.data.ShardsUser;
import net.crankedpvp.storageutils.StorageUtils;
import net.crankedpvp.storageutils.utils.SaveLoadManager;
import org.bukkit.Bukkit;

import java.io.File;
import java.util.UUID;

@Getter
public class ReviveManager extends SaveLoadManager<ReviveUser> {

    private final static String dataFolder = "/data";

    public ReviveManager() {
        super(CrankedRevivePlugin.getInstance(), StorageUtils.getInstance().getGson(), dataFolder, ReviveUser.class);
    }

    public void addReviveLog(UUID uuid, ReviveLog reviveLog) {
        getReviveUser(uuid).getReviveLogs().add(reviveLog);
    }


    public ReviveUser getReviveUser(UUID key) {
        if (!containsKey(key.toString())) {

            File file = new File(CrankedRevivePlugin.getInstance().getDataFolder() + dataFolder, key + ".json");
            if(file.exists()) {
                super.load(file);
            } else {
                if (!containsKey(key.toString())) {
                    addToCache(new ReviveUser(key));
                }
            }

        }

        return getFromCache(key.toString());
    }

}
