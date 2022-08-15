package net.crankedpvp.spawners.listeners;

import net.crankedpvp.spawners.SpawnerPlugin;
import net.crankedpvp.spawners.utils.MobStackerUtils;
import org.bukkit.entity.EntityType;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.SpawnerSpawnEvent;

import java.util.ArrayList;
import java.util.List;

public class SpawnerSpawnListener implements Listener {
    private final MobStackerUtils mobStackerUtils;
    private List<EntityType> stackMobs;

    public SpawnerSpawnListener(SpawnerPlugin plugin) {
        this.mobStackerUtils = plugin.getMobStackerUtils();
        this.stackMobs = new ArrayList<>();
        stackMobs.add(EntityType.BLAZE);
        stackMobs.add(EntityType.SKELETON);
        stackMobs.add(EntityType.ZOMBIE);
        stackMobs.add(EntityType.SPIDER);
        stackMobs.add(EntityType.CAVE_SPIDER);
    }


    @EventHandler(priority = EventPriority.LOW)
    public void stopMobSpawn(SpawnerSpawnEvent e) {
        if (stackMobs.contains(e.getEntityType())) {
            mobStackerUtils.stackMobs(e);
        } else {
            e.setCancelled(true);
        }
    }
}
