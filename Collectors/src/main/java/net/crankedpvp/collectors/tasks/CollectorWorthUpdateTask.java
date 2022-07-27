package net.crankedpvp.collectors.tasks;

import net.crankedpvp.collectors.collector.Collector;
import net.crankedpvp.collectors.collector.CollectorManager;
import org.bukkit.scheduler.BukkitRunnable;

public class CollectorWorthUpdateTask extends BukkitRunnable {

    private final CollectorManager collectorManager;

    public CollectorWorthUpdateTask() {
        this.collectorManager = CollectorManager.DELEGATE;
    }

    @Override
    public void run() {
        this.collectorManager.forEach(Collector::update);
    }
}
