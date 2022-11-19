package net.crankedpvp.spawners.utils;

import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.ChunkUtils;
import net.crankedpvp.crankedutils.utils.EntityUtils;
import net.crankedpvp.spawners.SpawnerPlugin;
import net.crankedpvp.spawners.data.spawners.SpawnerData;
import org.bukkit.Bukkit;
import org.bukkit.Chunk;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftEntity;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.SpawnerSpawnEvent;

import java.util.HashMap;
import java.util.List;
import java.util.UUID;


public class MobStackerUtils {

    private final HashMap<Entity, Integer> mobMap;

    public MobStackerUtils() {
        this.mobMap = new HashMap<>();
        int delayS = 30;
        Bukkit.getScheduler().scheduleSyncRepeatingTask(SpawnerPlugin.getInstance(), () -> {
            for (Entity entity : mobMap.keySet()) {
                if (!entity.isValid() || entity.isDead()) {
                    mobMap.remove(entity);
                    continue;
                }
                stackMobs(entity);
            }
        }, 40L, delayS * 20L);
    }

    public static void onDisable() {
        for (World world : Bukkit.getWorlds()) {
            for (Entity entity : world.getEntities()) {
                if (!(entity instanceof Player) && !(entity instanceof ArmorStand)) {
                    entity.remove();
                }
            }
        }
    }

    public HashMap<Entity, Integer> getMobMap() {
        return mobMap;
    }

    public int getStackSize(Entity entity) {
        return mobMap.getOrDefault(entity.getUniqueId(), 1);
    }

    public void setStackSize(Entity entity, int size) {
        entity.setCustomName(CC.RedB + EntityUtils.getEntityName(entity.getType()) + " " + CC.Gray + "[" + CC.White + "x " + CC.Underline + size + CC.Gray + "]");
        mobMap.put(entity, size);
    }

    public boolean isStackedMob(Entity entity) {
        return mobMap.containsKey(entity.getUniqueId());
    }

    public void removeStackedMob(Entity entity) {
        if (!entity.isDead()) entity.remove();
        mobMap.remove(entity.getUniqueId());
    }

    public void stackMobs(SpawnerSpawnEvent event) {
        //Chunk chunk = ChunkUtils.getChunkIfLoaded((int) Math.floor(event.getEntity().getLocation().getX()), (int) Math.floor(event.getEntity().getLocation().getX()), event.getLocation().getWorld());
        Chunk chunk = event.getLocation().getChunk();

        if (chunk == null) {
            System.out.println("[Spawners] Skipping because chunk is null");
            event.setCancelled(true);
            return;
        }
        List<CraftEntity> entities = ChunkUtils.getEntitiesInChunk(chunk);
        int entityStack = 0;
        Entity entity = event.getEntity();
        Location location = event.getSpawner().getLocation();
        SpawnerData data = SpawnerPlugin.getInstance().getSpawnerManager().getSpawnerData(location);

        int size;

        if (entity.getType() == EntityType.BLAZE) {
            size = entityStack + (data != null ? (data.getSpawnerAmount()*10)+100 : 100);


        } else {
            size = entityStack + (data != null ? data.getSpawnerAmount() : 100);
        }

        int stackSize = 0;
        Entity highestStackedEntity = null;


        for (Entity nearbyEntity : entities) {
            if (nearbyEntity.getType() != entity.getType()) continue;
            if (!isStackedMob(nearbyEntity)) continue;
            if (getStackSize(nearbyEntity) <= stackSize) continue;
            highestStackedEntity = nearbyEntity;
            stackSize = getStackSize(nearbyEntity);
        }
        if (highestStackedEntity == null) {
            setStackSize(entity, size);

        } else {
            setStackSize(highestStackedEntity, stackSize + size);
            removeStackedMob(entity);
            event.setCancelled(true);
        }
    }

    public void stackMobs(Entity entity) {
        int stackSize = 0;
        Entity highestStackedEntity = null;

        for (Entity nearbyEntity : entity.getNearbyEntities(8, 3, 8)) {
            if (nearbyEntity.getType() != entity.getType()) continue;
            if (!isStackedMob(nearbyEntity)) continue;
            if (getStackSize(nearbyEntity) <= stackSize) continue;
            highestStackedEntity = nearbyEntity;
            stackSize = getStackSize(highestStackedEntity);
        }
        if (highestStackedEntity == null) {
            setStackSize(highestStackedEntity, getStackSize(entity));
        } else {
            setStackSize(highestStackedEntity, stackSize + getStackSize(entity));
            removeStackedMob(entity);
        }
    }

}
