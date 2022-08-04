package net.crankedpvp.crankedutils.listeners;

import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerPickupItemEvent;

public class PlayerListener implements Listener {
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onPlayerPickup(PlayerPickupItemEvent event) {
        long time;
        if (event.getItem().hasMetadata("protectedItem") && ((time = event.getItem().getMetadata("protectedItem").get(0).asLong()) == -1L || time > System.currentTimeMillis()) && !event.getItem().getMetadata("protectedOwner").get(0).asString().equals(event.getPlayer().getUniqueId().toString())) {
            event.setCancelled(true);
        }
    }
}
