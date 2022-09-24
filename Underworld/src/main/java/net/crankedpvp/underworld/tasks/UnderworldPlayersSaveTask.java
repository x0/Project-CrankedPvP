package net.crankedpvp.underworld.tasks;

import net.crankedpvp.underworld.UnderworldPlugin;
import net.crankedpvp.underworld.struct.levels.UnderworldPlayerManager;
import org.bukkit.scheduler.BukkitRunnable;

public class UnderworldPlayersSaveTask extends BukkitRunnable {

    private final UnderworldPlayerManager underworldPlayerManager;

    public UnderworldPlayersSaveTask(UnderworldPlugin plugin) {
        this.underworldPlayerManager = plugin.getUnderworldPlayerManager();
    }

    @Override
    public void run() {
        this.underworldPlayerManager.saveAll();
        System.out.println("saving underworld player data");
    }
}
