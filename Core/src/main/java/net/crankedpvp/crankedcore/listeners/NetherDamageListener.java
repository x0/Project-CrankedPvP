package net.crankedpvp.crankedcore.listeners;

import net.crankedpvp.crankedcore.CrankedCore;
import net.crankedpvp.crankedcore.utils.ConfigManager;
import net.crankedpvp.crankedutils.CrankedUtils;
import net.crankedpvp.crankedutils.utils.DamageHandler;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class NetherDamageListener implements Listener {
    @EventHandler
    public void increaseDamage(EntityDamageByEntityEvent event) {
        if (event.isCancelled() || event.getDamage() <=0) return;
        if (event.getDamager() instanceof Player && event.getEntity() instanceof Player) {
            if (event.getDamager().getLocation().getWorld().getName().equals("world_nether")) {
                double buff = CrankedCore.getInstance().getConfigManager().getConfig(ConfigManager.ConfigFile.SETTINGS).getDouble("nether-increase-amount-percent");
                CrankedUtils.getInstance().getDamageHandler().increaseDamage(buff, event, "NetherBuff");
            }
        }
    }
}
