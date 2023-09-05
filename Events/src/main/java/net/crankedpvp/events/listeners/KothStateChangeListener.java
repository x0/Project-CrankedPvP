package net.crankedpvp.events.listeners;

import com.golfing8.kore.event.KothEndEvent;
import com.golfing8.kore.event.KothStartEvent;
import com.golfing8.kore.object.Koth;
import net.crankedpvp.events.EventsPlugin;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;

public class KothStateChangeListener implements Listener {

    private final EventsPlugin plugin;
    public KothStateChangeListener(EventsPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler(priority = EventPriority.HIGH)
    public void checkKothStart(KothStartEvent event) {
        if(event.getKoth() == null) return;
        if(event.getKoth().getName().equals("Citadel")) {
            this.plugin.getCitadelManager().setActive(true);
            return;
        }
        if(event.getKoth().getName().equals("Volcanic")) {
            this.plugin.getWarpKothManager().setActive(true);
            return;
        }
        this.plugin.getServer().getScheduler().runTaskLater(this.plugin, () -> this.plugin.getEventsInventory().updateKothItem(), 5L);
    }

    @EventHandler(priority = EventPriority.HIGH)
    public void checkKothStart(KothEndEvent event) {
        if(event.getKoth() == null) return;
        if(event.getKoth().getName().equals("Citadel")) {
            this.plugin.getCitadelManager().setActive(false);
            return;
        }
        if(event.getKoth().getName().equals("Volcanic")) {
            this.plugin.getWarpKothManager().setActive(false);
            return;
        }
        this.plugin.getServer().getScheduler().runTaskLater(this.plugin, () -> this.plugin.getEventsInventory().updateKothItem(), 5L);
    }
}
