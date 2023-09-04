package net.crankedpvp.crankedcore.tasks;

import net.crankedpvp.crankedcore.CrankedCore;
import org.bukkit.scheduler.BukkitRunnable;

public class NetherPvPEndTask extends BukkitRunnable {

    private int time = 300;

    @Override
    public void run() {
        time--;

        if (time <= 0) {
            CrankedCore.getInstance().getNetherPvPQueueManager().cancelMatch();
        }
    }
}
