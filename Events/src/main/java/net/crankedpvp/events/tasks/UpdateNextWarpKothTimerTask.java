package net.crankedpvp.events.tasks;

import com.golfing8.kore.FactionsKore;
import com.golfing8.kore.feature.KothFeature;
import net.crankedpvp.events.EventsPlugin;
import net.crankedpvp.events.inventories.WarpKothInventory;
import org.bukkit.Bukkit;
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
        System.out.println(this.plugin.getTimeUntilNextWarpKoth());
        if(this.plugin.getTimeUntilNextCitadel() == 0L) {
            KothFeature kothFeature = FactionsKore.get().getFeature(KothFeature.class);
            kothFeature.startKoth(kothFeature.getKoth("Volcanic"));
            Bukkit.broadcastMessage("WARP KOTH EVENT STARTED WEEWOO");
            this.plugin.getWarpKothManager().setActive(true);
        }
        warpKothInventory.updateInformationItem();
    }

}
