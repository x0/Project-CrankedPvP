package net.crankedpvp.spawners.struct.ftop;

import net.crankedpvp.spawners.SpawnerPlugin;
import org.bukkit.scheduler.BukkitRunnable;

public class RecalculationTask extends BukkitRunnable {

    private final FactionsTopManager factionsTopManager;

    public RecalculationTask(SpawnerPlugin plugin) {
        this.factionsTopManager = plugin.getFactionsTopManager();
    }

    @Override
    public void run() {
        this.factionsTopManager.recalculateFactionsTop();
    }
}
