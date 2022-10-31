package net.crankedpvp.underworld.tasks;

import org.bukkit.scheduler.BukkitRunnable;

public class UnderworldWarpTask extends BukkitRunnable {

    private int teleportWarmupTime;

    public UnderworldWarpTask() {
        this.teleportWarmupTime = 5;
    }

    @Override
    public void run() {

    }

    private void decrementTime() {
        this.teleportWarmupTime--;
    }
}
