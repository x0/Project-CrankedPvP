package net.crankedpvp.events.tasks;

import com.golfing8.kore.FactionsKore;
import com.golfing8.kore.feature.KothFeature;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.events.EventsPlugin;
import net.crankedpvp.events.inventories.WarpKothInventory;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

public class UpdateNextWarpKothTimerTask extends BukkitRunnable {

    private final WarpKothInventory warpKothInventory;
    private final EventsPlugin plugin;

    public UpdateNextWarpKothTimerTask(EventsPlugin plugin) {
        this.plugin = plugin;
        this.warpKothInventory = plugin.getWarpKothInventory();
    }

    @Override
    public void run() {
        if(this.plugin.getTimeUntilNextWarpKoth() < -1000L) return;
        if(this.plugin.getTimeUntilNextWarpKoth() <= 0L) {
            this.plugin.getWarpKothManager().startEvent();
        }
        warpKothInventory.updateInformationItem();
    }

}
