package net.crankedpvp.staritems.listeners;

import net.crankedpvp.crankedutils.events.ArmorEquipEvent;
import net.crankedpvp.crankedutils.utils.WorldGuardUtils;
import net.crankedpvp.staritems.StarItemsAPI;
import net.crankedpvp.staritems.StarItemsPlugin;
import net.crankedpvp.staritems.struct.StarItem;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerJoinEvent;

public class PlayerListener implements Listener {

    private StarItemsPlugin plugin;
    public PlayerListener(StarItemsPlugin plugin) {
        this.plugin = plugin;
    }


    @EventHandler(priority = EventPriority.HIGH)
    public void onJoin(PlayerJoinEvent event) {
        Bukkit.getScheduler().runTaskLater(this.plugin, () -> {
            StarItemsAPI.refreshStarItemForPlayer(event.getPlayer());
        }, 30L);

    }

    @EventHandler
    public void onDeath(PlayerDeathEvent event) {
        if (event.getEntity() != null) {
            Bukkit.getScheduler().runTaskLater(this.plugin, () -> {
                StarItemsAPI.refreshStarItemForPlayer(event.getEntity());
            }, 30L);
        }
    }

    @EventHandler(priority = EventPriority.HIGH)
    public void onArmorChange(ArmorEquipEvent event) {
        if (event.getOldArmorPiece() != null && event.getOldArmorPiece().getType() != Material.AIR) {
            if (StarItemsAPI.itemHasStarItemEquipped(event.getOldArmorPiece())) {
                StarItem starItem = StarItemsAPI.getEquippedStarItem(event.getOldArmorPiece());
                assert starItem != null;
                starItem.onUnequip(event.getPlayer());
                StarItemsPlugin.getInstance().getStarItemManager().getCachedPlayers().remove(event.getPlayer());
            }
        }
        if (event.getNewArmorPiece() != null && event.getNewArmorPiece().getType() != Material.AIR) {
            if (StarItemsAPI.itemHasStarItemEquipped(event.getNewArmorPiece())) {
                StarItem starItem = StarItemsAPI.getEquippedStarItem(event.getNewArmorPiece());
                assert starItem != null;
                starItem.onEquip(event.getPlayer());
                StarItemsPlugin.getInstance().getStarItemManager().getCachedPlayers().put(event.getPlayer(), starItem);
            }
        }
    }


    @EventHandler(priority = EventPriority.LOW)
    public void onAttack(EntityDamageByEntityEvent event) {
        Entity attacker = event.getDamager();
        Entity attacked = event.getEntity();
        if (attacked instanceof Player) {
            Player player = (Player) attacked;
            if(!StarItemsAPI.playerHasStarItemInCache(player)) return;
            StarItem starItem = StarItemsAPI.getStarItemFromCache(player);
            if(starItem == null) return;
            if (!WorldGuardUtils.canPvPInRegion(attacked.getLocation()) || !WorldGuardUtils.canPvPInRegion(attacker.getLocation())) return;
            starItem.onAttacked(player, attacker, event);
        }
        if (attacker instanceof Player) {
            Player player = (Player) attacker;
            if(!StarItemsAPI.playerHasStarItemInCache(player)) return;
            StarItem starItem = StarItemsAPI.getStarItemFromCache(player);
            if(starItem == null) return;
            if (!WorldGuardUtils.canPvPInRegion(attacked.getLocation()) || !WorldGuardUtils.canPvPInRegion(attacker.getLocation())) return;
            starItem.onAttack(player, attacked, event);
        }
    }

}
