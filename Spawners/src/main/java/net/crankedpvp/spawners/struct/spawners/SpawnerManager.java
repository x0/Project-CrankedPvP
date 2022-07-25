package net.crankedpvp.spawners.struct.spawners;

import net.crankedpvp.spawners.data.spawners.SpawnerData;
import org.bukkit.Chunk;
import org.bukkit.Location;
import org.bukkit.block.BlockState;
import org.bukkit.block.CreatureSpawner;
import org.bukkit.entity.EntityType;

import java.util.HashMap;
import java.util.Map;

public class SpawnerManager {

    private boolean loading = false;
    private final Map<Location, SpawnerData> spawnersMap;

    public SpawnerManager() {
        this.spawnersMap = new HashMap<>();
    }

    public void add(Location location, SpawnerData spawnerData) {
        this.spawnersMap.put(location, spawnerData);
    }

    public Map<Location, SpawnerData> getSpawnersMap() {
        return this.spawnersMap;
    }

    public void remove(Location location) {
        this.spawnersMap.remove(location);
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


    public SpawnerData findSpawnerData(Location location) {
        return this.spawnersMap.get(location);
    }
}

