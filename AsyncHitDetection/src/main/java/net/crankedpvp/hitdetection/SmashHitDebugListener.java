package net.crankedpvp.hitdetection;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

class SmashHitDebugListener implements Listener {
	private final HitDetectionPlugin plugin;

	SmashHitDebugListener(HitDetectionPlugin pl) {
		plugin = pl;
	}


	@EventHandler (priority = EventPriority.LOWEST)
	public void onEntityDamageByEntityEvent(EntityDamageByEntityEvent e) {
		if( e.getDamager() instanceof Player && e.getEntity() instanceof Player ) {
			plugin.getLogger().info( " --- HitDetectionPlugin Debug --- " );
			plugin.getLogger().info( "Attacker: " + e.getDamager().getName() + ", victim: " + e.getEntity().getName() );
			plugin.getLogger().info( "Final damage: " + e.getFinalDamage() );
		}
	}
}