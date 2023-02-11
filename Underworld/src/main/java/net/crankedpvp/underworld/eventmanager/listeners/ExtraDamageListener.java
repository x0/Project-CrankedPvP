package net.crankedpvp.underworld.eventmanager.listeners;

import net.crankedpvp.bosses.BossPlugin;
import net.crankedpvp.bosses.struct.Boss;
import net.crankedpvp.underworld.UnderworldPlugin;
import net.crankedpvp.underworld.eventmanager.struct.EventType;
import net.crankedpvp.underworld.struct.mobs.UnderworldBoss;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class ExtraDamageListener implements Listener {

    private final UnderworldPlugin plugin;
    public ExtraDamageListener(UnderworldPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void entityDamage(EntityDamageByEntityEvent event) {
        if(event.getEntity() == null || event.getDamager() == null) return;
        if(!BossPlugin.getInstance().getBossManager().isBoss(event.getEntity())) return;
        Boss boss = BossPlugin.getInstance().getBossManager().getBoss(event.getEntity());
        if(!(boss instanceof UnderworldBoss)) return;
        if(!this.plugin.getEventManager().isActive(EventType.MOB_DAMAGE)) return;
        event.setDamage(event.getDamage() * this.plugin.getEventManager().getMultiplier(EventType.MOB_DAMAGE));
    }
}
