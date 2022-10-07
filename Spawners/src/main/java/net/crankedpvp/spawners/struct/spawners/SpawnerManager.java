package net.crankedpvp.spawners.struct.spawners;

import net.crankedpvp.spawners.SpawnerPlugin;
import net.crankedpvp.spawners.data.spawners.SpawnerData;
import net.crankedpvp.storageutils.StorageUtils;
import net.crankedpvp.storageutils.utils.SaveLoadManager;
import org.bukkit.Chunk;
import org.bukkit.Location;
import org.bukkit.block.BlockState;
import org.bukkit.block.CreatureSpawner;
import org.bukkit.entity.EntityType;

import java.util.HashMap;
import java.util.Map;

public class SpawnerManager extends SaveLoadManager<SpawnerData> {


    public SpawnerManager(SpawnerPlugin plugin) {
        super(plugin, StorageUtils.getInstance().getGson(), "/data", SpawnerData.class);
    }

    public SpawnerData getSpawnerData(Location location, EntityType type, int amount) {
        if (!containsKey(SpawnerData.locationToString(location))) {
            SpawnerData spawnerData = new SpawnerData(type, amount, location);
            addToCache(spawnerData);
        }
        return getFromCache(SpawnerData.locationToString(location));

    }

    public SpawnerData getSpawnerData(Location location) {
        return getFromCache(SpawnerData.locationToString(location));

    }


    public static boolean canPlaceStackedSpawnerInThisChunk(Chunk chunk, EntityType spawnertype) {
        for (BlockState blockState : chunk.getTileEntities()) {
            if (blockState instanceof CreatureSpawner) {
                EntityType type = ((CreatureSpawner) blockState).getSpawnedType();
                if (type == spawnertype) {
                    return false;
                }
            }
        }
        return true;
    }

}

