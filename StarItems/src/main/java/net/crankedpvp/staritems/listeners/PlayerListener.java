package net.crankedpvp.staritems.listeners;

import net.crankedpvp.crankedutils.events.ArmorEquipEvent;
import net.crankedpvp.crankedutils.utils.WorldGuardUtils;
import net.crankedpvp.staritems.StarItemsAPI;
import net.crankedpvp.staritems.StarItemsPlugin;
import net.crankedpvp.staritems.staritems.Bonanza;
import net.crankedpvp.staritems.staritems.Chroma;
import net.crankedpvp.staritems.struct.StarItem;
import net.crankedpvp.staritems.tasks.ChromaPacketTask;
import net.crankedpvp.staritems.tasks.BonanzaPacketTask;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerJoinEvent;

import java.util.List;

public class PlayerListener implements Listener {

    private StarItemsPlugin plugin;
    public PlayerListener(StarItemsPlugin plugin) {
        this.plugin = plugin;
    }


    @EventHandler(priority = EventPriority.LOW)
    public void placeStarItem(PlayerInteractEvent event) {
        if(event.getItem() == null || event.getItem().getType() == Material.AIR) return;
        if(StarItemsAPI.isStarItem(event.getItem())) {
            event.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.HIGH)
    public void onJoin(PlayerJoinEvent event) {
        Bukkit.getScheduler().runTaskLater(this.plugin, () -> StarItemsAPI.refreshStarItemForPlayer(event.getPlayer()), 30L);

    }

    @EventHandler
    public void onDeath(PlayerDeathEvent event) {
        if (event.getEntity() != null) {
            StarItemsPlugin.getInstance().getStarItemManager().removeFromCacheCompletely(event.getEntity());
        }
    }

    @EventHandler(priority = EventPriority.HIGH)
    public void onArmorChange(ArmorEquipEvent event) {
        if (event.getOldArmorPiece() != null && event.getOldArmorPiece().getType() != Material.AIR) {
            if (StarItemsAPI.itemHasStarItemEquipped(event.getOldArmorPiece())) {
                StarItem starItem = StarItemsAPI.getEquippedStarItem(event.getOldArmorPiece());
                assert starItem != null;
                starItem.onUnequip(event.getPlayer());
                //StarItemsPlugin.getInstance().getStarItemManager().getCachedPlayers().remove(event.getPlayer());
                StarItemsPlugin.getInstance().getStarItemManager().removeFromCache(event.getPlayer(), starItem);
            }
        }
        if (event.getNewArmorPiece() != null && event.getNewArmorPiece().getType() != Material.AIR) {
            if (StarItemsAPI.itemHasStarItemEquipped(event.getNewArmorPiece())) {
                StarItem starItem = StarItemsAPI.getEquippedStarItem(event.getNewArmorPiece());
                assert starItem != null;
                starItem.onEquip(event.getPlayer());
                StarItemsPlugin.getInstance().getStarItemManager().addToCache(event.getPlayer(), starItem);
                //StarItemsPlugin.getInstance().getStarItemManager().getCachedPlayers().put(event.getPlayer(), starItem);
            }
        }
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void armorChangeEvent(ArmorEquipEvent event) {

        if (event.getOldArmorPiece() != null && event.getOldArmorPiece().getType() != Material.AIR) {
            if (StarItemsAPI.itemHasStarItemEquipped(event.getOldArmorPiece())) {
                StarItem starItem = StarItemsAPI.getEquippedStarItem(event.getOldArmorPiece().clone());
                if(starItem instanceof Chroma) {
                    ChromaPacketTask.playersWithChromaEquipped.remove(event.getPlayer());
                } else if(starItem instanceof Bonanza) {
                    BonanzaPacketTask.playersWithCplateEquipped.remove(event.getPlayer());
                }
            }
        }
        if (event.getNewArmorPiece() != null && event.getNewArmorPiece().getType() != Material.AIR) {
            if (StarItemsAPI.itemHasStarItemEquipped(event.getNewArmorPiece())) {
                StarItem starItem = StarItemsAPI.getEquippedStarItem(event.getNewArmorPiece());
                if(starItem instanceof Chroma) {
                    ChromaPacketTask.playersWithChromaEquipped.put(event.getPlayer(), event.getNewArmorPiece().clone());
                } else if(starItem instanceof Bonanza) {
                    BonanzaPacketTask.playersWithCplateEquipped.put(event.getPlayer(), event.getNewArmorPiece().clone());
                }
            }
        }
    }


    @EventHandler(priority = EventPriority.LOW)
    public void playerReceiveDamage(EntityDamageByEntityEvent event) {
        Entity damager = event.getDamager();
        Entity victim = event.getEntity();
        if (victim instanceof Player) {
            Player player = (Player) victim;
            if(!StarItemsAPI.playerHasStarItemInCache(player)) return;
            List<StarItem> starItems = StarItemsAPI.getStarItemFromCache(player);
            if(starItems == null || starItems.size() == 0) return;
            if (!WorldGuardUtils.canPvPInRegion(victim.getLocation()) || !WorldGuardUtils.canPvPInRegion(damager.getLocation())) return;
            for(StarItem starItem : starItems)
                starItem.onIncomingDamage(player, damager, event);
        }
    }

    @EventHandler(priority = EventPriority.LOW)
    public void playerSendDamage(EntityDamageByEntityEvent event) {
        Entity damager = event.getDamager();
        Entity victim = event.getEntity();
        if (damager instanceof Player) {
            Player player = (Player) damager;
            if(!StarItemsAPI.playerHasStarItemInCache(player)) return;
            List<StarItem> starItems = StarItemsAPI.getStarItemFromCache(player);
            if(starItems == null || starItems.size() == 0) return;
            if (!WorldGuardUtils.canPvPInRegion(victim.getLocation()) || !WorldGuardUtils.canPvPInRegion(damager.getLocation())) return;
            for(StarItem starItem : starItems)
                starItem.onOutgoingDamage(player, victim, event);
        }
    }

}
