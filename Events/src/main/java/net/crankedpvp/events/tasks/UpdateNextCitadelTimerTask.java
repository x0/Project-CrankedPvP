package net.crankedpvp.events.tasks;

import com.golfing8.kore.FactionsKore;
import com.golfing8.kore.feature.KothFeature;
import com.massivecraft.factions.Factions;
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
            FactionsKore.get().getFeature(KothFeature.class).getKoth("Citadel").setActive(true);
            Bukkit.broadcastMessage("CITADEL STARTED WEEWOO");
            this.plugin.getCitadelManager().setActive(true);
        }
        citadelInventory.updateInformationItem();
    }

}
