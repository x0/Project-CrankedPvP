package net.crankedpvp.crankedarmor.bard.tasks;

import net.crankedpvp.crankedarmor.CrankedArmor;
import org.bukkit.scheduler.BukkitRunnable;

public class CheckCachesTask extends BukkitRunnable {

    private CrankedArmor plugin;
    public CheckCachesTask(CrankedArmor plugin) {
        this.plugin = plugin;
    }

    @Override
    public void run() {
        this.plugin.getBardStrengthCache().checkCache();
        this.plugin.getBardResistanceCache().checkCache();
    }

}
