package net.crankedpvp.lootfilter.data;

import net.crankedpvp.lootfilter.LootFilterPlugin;
import net.crankedpvp.storageutils.StorageUtils;
import net.crankedpvp.storageutils.utils.SaveLoadManager;

import java.util.HashMap;
import java.util.UUID;

public class LootFilterManager extends SaveLoadManager<LootFilterData> {
    public LootFilterManager() {
        super(LootFilterPlugin.getInstance(), StorageUtils.getInstance().getGson(), "data/", LootFilterData.class);
    }

    public LootFilterData getLootFilterData(UUID uuid) {
        if (getFromCache(uuid.toString()) == null) {
            addToCache(new LootFilterData(uuid, new HashMap<>()));
        }
        return getFromCache(uuid.toString());
    }
}
