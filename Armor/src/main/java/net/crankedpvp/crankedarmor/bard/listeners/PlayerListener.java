package net.crankedpvp.crankedarmor.bard.listeners;

import net.crankedpvp.crankedarmor.CrankedArmor;
import net.crankedpvp.crankedarmor.bard.cache.BardResistanceCache;
import net.crankedpvp.crankedarmor.bard.cache.BardStrengthCache;
import net.crankedpvp.crankedutils.CrankedUtils;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class PlayerListener implements Listener {

    private final CrankedArmor plugin;
    public PlayerListener(CrankedArmor plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void dealMoreDamageWithStrength(EntityDamageByEntityEvent event) {
        if(event.getEntity() == null || !(event.getEntity() instanceof Player)) return;
        if(event.getDamager() == null || !(event.getDamager() instanceof Player)) return;

        BardStrengthCache bardStrengthCache = this.plugin.getBardStrengthCache();

        Player player = (Player) event.getDamager();
        if(!bardStrengthCache.isInCache(player)) return;

        CrankedUtils.getInstance().getDamageHandler().increaseDamage(5, event, "Bard Strength");
    }

    @EventHandler
    public void receiveLessDamageWithResistance(EntityDamageByEntityEvent event) {
        if(event.getEntity() == null || !(event.getEntity() instanceof Player)) return;
        if(event.getDamager() == null || !(event.getDamager() instanceof Player)) return;

        BardResistanceCache bardResistanceCache = this.plugin.getBardResistanceCache();

        Player player = (Player) event.getEntity();
        if(!bardResistanceCache.isInCache(player)) return;

        CrankedUtils.getInstance().getDamageHandler().reduceDamage(5, event, "Bard Resistance");
    }
}
