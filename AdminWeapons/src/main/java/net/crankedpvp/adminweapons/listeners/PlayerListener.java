package net.crankedpvp.adminweapons.listeners;

import net.crankedpvp.adminweapons.AdminWeaponsAPI;
import net.crankedpvp.adminweapons.AdminWeaponsPlugin;
import net.crankedpvp.adminweapons.struct.AdminWeapon;
import net.crankedpvp.crankedutils.utils.WorldGuardUtils;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class PlayerListener implements Listener {

    private AdminWeaponsPlugin plugin;
    public PlayerListener(AdminWeaponsPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler(priority = EventPriority.LOW)
    public void playerReceiveDamage(EntityDamageByEntityEvent event) {
        Entity damager = event.getDamager();
        Entity victim = event.getEntity();

        if (victim instanceof Player) {
            Player player = (Player) victim;
            AdminWeapon adminWeapon = AdminWeaponsAPI.getPlayersHeldAdminWeapon(player);
            if(adminWeapon == null) return;
            if (!WorldGuardUtils.canPvPInRegion(victim.getLocation()) || !WorldGuardUtils.canPvPInRegion(damager.getLocation())) return;
            adminWeapon.onIncomingDamage(player, damager, event);
        }
    }

    @EventHandler(priority = EventPriority.LOW)
    public void playerSendDamage(EntityDamageByEntityEvent event) {
        Entity damager = event.getDamager();
        Entity victim = event.getEntity();
        if (damager instanceof Player) {
            Player player = (Player) damager;
            AdminWeapon adminWeapon = AdminWeaponsAPI.getPlayersHeldAdminWeapon(player);
            if(adminWeapon == null) return;
            if (!WorldGuardUtils.canPvPInRegion(victim.getLocation()) || !WorldGuardUtils.canPvPInRegion(damager.getLocation())) return;
            adminWeapon.onOutgoingDamage(player, victim, event);
        }
    }
}
