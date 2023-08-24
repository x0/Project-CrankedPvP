package net.crankedpvp.underworld.eventmanager.listeners;

import net.crankedpvp.bosses.BossPlugin;
import net.crankedpvp.bosses.struct.Boss;
import net.crankedpvp.crankedutils.CrankedUtils;
import net.crankedpvp.underworld.UnderworldPlugin;
import net.crankedpvp.underworld.eventmanager.calculator.EventCalculator;
import net.crankedpvp.underworld.eventmanager.struct.EventType;
import net.crankedpvp.underworld.struct.mobs.UnderworldBoss;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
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
        if(event.getEntity() == null || event.getEntity() instanceof Player || !(event.getEntity() instanceof LivingEntity) || event.getDamager() == null || !(event.getDamager() instanceof Player)) return;
        if(!BossPlugin.getInstance().getBossManager().isBoss(event.getEntity())) return;

        LivingEntity livingEntity = ((LivingEntity) event.getEntity());
        Boss boss = BossPlugin.getInstance().getBossManager().getBoss(livingEntity);
        if(!(boss instanceof UnderworldBoss)) return;
        if(!this.plugin.getGlobalEventManager().isActive(EventType.MOB_DAMAGE)) return;
        //CrankedUtils.getInstance().getDamageHandler().increaseDamage(getPercentageFromMultiplier(this.plugin.getGlobalEventManager().getMultiplier(EventType.MOB_DAMAGE)), event, "Mob Damage Event");
        Player player = (Player) event.getDamager();
        CrankedUtils.getInstance().getDamageHandler().increaseDamage(getPercentageFromMultiplier(EventCalculator.getInstance().getExtraDamageFor(player)), event, "Mob Damage Event");
        boss.updateBossDisplayNameAndHealthDisplay(livingEntity);
    }

    private double getPercentageFromMultiplier(double multiplier) {
        multiplier = multiplier - 1;
        return multiplier * 100;
    }
}
