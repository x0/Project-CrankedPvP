package net.crankedpvp.crankedcore.listeners;

import org.bukkit.entity.Entity;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;

public class AntiDrownListener implements Listener {
    @EventHandler
    public void onDrown(EntityDamageEvent e) {
        Entity ent = e.getEntity();
        if (ent instanceof org.bukkit.entity.Blaze &&
                e.getCause() == EntityDamageEvent.DamageCause.DROWNING)
            e.setCancelled(true);
    }
}
