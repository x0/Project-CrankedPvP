package net.crankedpvp.collectors.listeners.spawnerlisteners;

import net.crankedpvp.collectors.collector.Collector;
import net.crankedpvp.collectors.collector.CollectorManager;
import net.crankedpvp.spawners.events.SpawnerBreakEvent;
import net.crankedpvp.spawners.events.SpawnerPlaceEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

public class SpawnerEvents implements Listener {

    @EventHandler
    public void onSpawnerBreakEvent(SpawnerBreakEvent event) {
        if (CollectorManager.DELEGATE.isCollectorContained(event.getLocation())) {
            Collector collector = CollectorManager.DELEGATE.getCollector(event.getLocation());
            collector.clearSpawners();
            collector.scanSpawners(collector.getLocation());
        }
    }

    @EventHandler
    public void onSpawnerPlaceEvent(SpawnerPlaceEvent event) {
        if (CollectorManager.DELEGATE.isCollectorContained(event.getLocation())) {
            Collector collector = CollectorManager.DELEGATE.getCollector(event.getLocation());
            collector.clearSpawners();
            collector.scanSpawners(collector.getLocation());
        }
    }
}
