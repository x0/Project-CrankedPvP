package net.crankedpvp.collectors.listeners.spawnerlisteners;

import net.crankedpvp.collectors.collector.Collector;
import net.crankedpvp.collectors.collector.CollectorManager;
import net.crankedpvp.spawners.SpawnerPlugin;
import org.bukkit.block.CreatureSpawner;
import org.bukkit.entity.EntityType;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;

public class SpawnerBlockBreakListener implements Listener {
    @EventHandler(priority = EventPriority.NORMAL)
    public void onBreak(BlockBreakEvent e) {
            if (SpawnerPlugin.getInstance().getSpawnerManager().getSpawnerData(e.getBlock().getLocation()) != null) {
                if (CollectorManager.DELEGATE.isCollectorContained(e.getBlock().getLocation())) {
                    Collector collector = CollectorManager.DELEGATE.getCollector(e.getBlock().getLocation());
                    CreatureSpawner spawner = (CreatureSpawner) e.getBlock().getState();
                    EntityType type = spawner.getSpawnedType();
                    collector.getSpawnersInChunk().remove(type);
                }
            }
        }
    }
