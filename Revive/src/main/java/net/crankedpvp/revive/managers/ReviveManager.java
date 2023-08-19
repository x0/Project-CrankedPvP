package net.crankedpvp.revive.managers;

import lombok.Getter;
import net.crankedpvp.revive.CrankedRevivePlugin;
import net.crankedpvp.revive.data.ReviveLog;
import net.crankedpvp.revive.data.ReviveUser;
import net.crankedpvp.storageutils.StorageUtils;
import net.crankedpvp.storageutils.utils.SaveLoadManager;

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
        if (getFromCache(key.toString()) == null) {
            super.load(new File(CrankedRevivePlugin.getInstance().getDataFolder() + dataFolder, key + ".json"));

            if (getFromCache(key.toString()) == null) {
                addToCache(new ReviveUser(UUID.fromString(key.toString())));
            }
        }

        return getFromCache(key.toString());
    }






}
