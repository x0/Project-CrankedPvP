package net.crankedpvp.revive.managers;

import lombok.Getter;
import net.crankedpvp.collect.struct.PlayerCollect;
import net.crankedpvp.revive.CrankedRevivePlugin;
import net.crankedpvp.revive.data.ReviveLog;
import net.crankedpvp.revive.data.ReviveUser;
import net.crankedpvp.storageutils.StorageUtils;
import net.crankedpvp.storageutils.utils.SaveLoadManager;

import java.util.*;

@Getter
public class ReviveManager extends SaveLoadManager<ReviveUser> {

    public ReviveManager() {
        super(CrankedRevivePlugin.getInstance(), StorageUtils.getInstance().getGson(), "/data", ReviveUser.class);
    }

    public void addReviveLog(UUID uuid, ReviveLog reviveLog) {
        getReviveUser(uuid).getReviveLogs().add(reviveLog);
    }


    public ReviveUser getReviveUser(UUID key) {
        if (getFromCache(key.toString()) == null) {
            addToCache(new ReviveUser(UUID.fromString(key.toString())));
        }
        return getFromCache(key.toString());
    }






}
