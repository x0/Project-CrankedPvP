package net.crankedpvp.crankedcore.struct.kits;

import net.crankedpvp.crankedcore.CrankedCore;
import net.crankedpvp.storageutils.StorageUtils;
import net.crankedpvp.storageutils.struct.NewSaveLoadManager;
import org.jetbrains.annotations.NotNull;

public class KitManager extends NewSaveLoadManager<String, Kit> {

    public KitManager() {
        super(CrankedCore.getInstance(), StorageUtils.getInstance().getGson(), "kits/", Kit.class);
    }

    @Override
    public String serialize(String s) {
        return s;
    }

    @Override
    public String deserialize(String s) {
        return s;
    }


}
