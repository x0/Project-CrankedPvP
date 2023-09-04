package net.crankedpvp.events.tasks;

import com.golfing8.kore.FactionsKore;
import com.golfing8.kore.feature.KothFeature;
import net.crankedpvp.events.EventsPlugin;
import net.crankedpvp.events.inventories.CitadelInventory;
import org.bukkit.Bukkit;
import org.bukkit.scheduler.BukkitRunnable;

public class UpdateNextCitadelTimerTask extends BukkitRunnable {

    private final CitadelInventory citadelInventory;
    private final EventsPlugin plugin;

    public UpdateNextCitadelTimerTask(EventsPlugin plugin) {
        this.plugin = plugin;
        this.citadelInventory = plugin.getCitadelInventory();
    }

    @Override
    public void run() {
        System.out.println(this.plugin.getTimeUntilNextCitadel());
        if(this.plugin.getTimeUntilNextCitadel() == 0L) {
            KothFeature kothFeature = FactionsKore.get().getFeature(KothFeature.class);
            kothFeature.startKoth(kothFeature.getKoth("Citadel"));
            Bukkit.broadcastMessage("CITADEL STARTED WEEWOO");
            this.plugin.getCitadelManager().setActive(true);
        }
        citadelInventory.updateInformationItem();
    }

}
