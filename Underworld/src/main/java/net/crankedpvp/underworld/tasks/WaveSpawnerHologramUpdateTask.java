package net.crankedpvp.underworld.tasks;

import net.crankedpvp.underworld.UnderworldPlugin;
import net.crankedpvp.underworld.struct.WaveSpawner;
import net.crankedpvp.underworld.struct.WaveSpawnerManager;
import org.bukkit.scheduler.BukkitRunnable;

public class WaveSpawnerHologramUpdateTask extends BukkitRunnable {

    private final WaveSpawnerManager waveSpawnerManager;

    public WaveSpawnerHologramUpdateTask(UnderworldPlugin plugin) {
        this.waveSpawnerManager = plugin.getWaveSpawnerManager();
    }

    @Override
    public void run() {
        for (WaveSpawner cacheValue : this.waveSpawnerManager.getCacheValues()) {
            cacheValue.checkAndUpdateWaveSpawnerStatus();
        }
    }
}
