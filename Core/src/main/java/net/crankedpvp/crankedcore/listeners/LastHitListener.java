package net.crankedpvp.crankedcore.listeners;

import net.crankedpvp.crankedcore.data.LastHitCache;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class LastHitListener implements Listener {

    @EventHandler
    public void lastHitCacheUpdate(EntityDamageByEntityEvent event) {
        if(event.getEntity() == null || event.getDamager() == null) return;
        if(!(event.getEntity() instanceof Player)) return;
        if(!(event.getDamager() instanceof Player)) return;

        Player entity = (Player) event.getEntity();
        Player damager = (Player) event.getDamager();

        LastHitCache.lastHitMapVictimAttacker.put(entity, damager);
    }
}
