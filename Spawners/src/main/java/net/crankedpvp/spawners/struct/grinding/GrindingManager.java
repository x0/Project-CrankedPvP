package net.crankedpvp.spawners.struct.grinding;

import lombok.Getter;
import net.crankedpvp.spawners.SpawnerPlugin;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Getter
public class GrindingManager {
    private Map<UUID, GrindingCache> grindingCacheMap;

    public GrindingManager() {
        this.grindingCacheMap = new HashMap<>();
        /*
        Bukkit.getScheduler().scheduleSyncRepeatingTask(SpawnerPlugin.getInstance(), ()-> {
            for (GrindingCache grindingCache : grindingCacheMap.values()) {
                grindingCache.claimGrindingRewards();
            }
        }, 40L, 10*20L);

         */

    }

    public GrindingCache getGrindingCache(Player player) {
        UUID uuid = player.getUniqueId();
        if (!grindingCacheMap.containsKey(uuid)) {
             grindingCacheMap.put(uuid, new GrindingCache(uuid));
        }
        return grindingCacheMap.get(uuid);
    }


}
