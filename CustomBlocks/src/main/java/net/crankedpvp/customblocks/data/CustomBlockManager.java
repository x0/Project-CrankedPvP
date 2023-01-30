package net.crankedpvp.customblocks.data;

import net.crankedpvp.customblocks.CustomBlocks;
import net.crankedpvp.customblocks.struct.CustomBlock;
import net.crankedpvp.crankedutils.utils.LocationUtils;
import net.crankedpvp.storageutils.utils.LocationDeserializer;
import net.crankedpvp.storageutils.utils.LocationSerializer;
import net.crankedpvp.storageutils.utils.SaveLoadManager;
import org.bukkit.Location;

public class CustomBlockManager extends SaveLoadManager<CustomBlock> {


    public CustomBlockManager(CustomBlocks plugin) {
        super(plugin, CustomBlocks.getInstance().getGson(), "/data", CustomBlock.class);
    }

    public CustomBlock getCustomBlockData(Location location) {
        return getFromCache(LocationSerializer.serialize(location));
    }

}

