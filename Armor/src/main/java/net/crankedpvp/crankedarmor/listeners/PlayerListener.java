package net.crankedpvp.crankedarmor.listeners;

import net.crankedpvp.crankedarmor.CrankedArmor;
import net.crankedpvp.crankedarmor.CrankedArmorAPI;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedarmor.struct.Weapon;
import net.crankedpvp.crankedarmor.struct.cache.ArmorSetCache;
import net.crankedpvp.crankedutils.events.ArmorEquipEvent;
import net.crankedpvp.crankedutils.utils.WorldGuardUtils;
import net.crankedpvp.crankedutils.utils.cache.CacheManager;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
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
import org.bukkit.inventory.ItemStack;

import java.util.Arrays;

public class PlayerListener  implements Listener {

    @EventHandler(priority = EventPriority.HIGH)
    public void onJoin(PlayerJoinEvent event) {
        Bukkit.getScheduler().runTaskLater(CrankedArmor.getInstance(), () -> {
            CrankedArmorAPI.refreshArmorSets(event.getPlayer());
        }, 30L);

    }

    @EventHandler
    public void onDeath(PlayerDeathEvent event) {
        if (event.getEntity() != null) {
            Bukkit.getScheduler().runTaskLater(CrankedArmor.getInstance(), () -> {
                CrankedArmorAPI.refreshArmorSets(event.getEntity());
            }, 30L);
        }
    }

    /*
    @EventHandler(priority = EventPriority.HIGH)
    public void onArmorChange(ArmorEquipEvent event) {
        ArmorSetCache cache = (ArmorSetCache) CacheManager.getInstance().getCachedPlayer(event.getPlayer()).getCache("armor_set");
        if (event.getOldArmorPiece() != null && event.getOldArmorPiece().getType() != Material.AIR) {
            if (CrankedArmorAPI.hasSetTypeOnItem(event.getOldArmorPiece()))
                cache.removeArmorSet(CrankedArmorAPI.getSetTypeOnItem(event.getOldArmorPiece()));
        }
        if (event.getNewArmorPiece() != null && event.getNewArmorPiece().getType() != Material.AIR) {
            if (CrankedArmorAPI.hasSetTypeOnItem(event.getNewArmorPiece()))
                cache.addArmorSet(CrankedArmorAPI.getSetTypeOnItem(event.getNewArmorPiece()));
        }
    }

     */

    @EventHandler(priority = EventPriority.HIGH)
    public void onArmorChange(ArmorEquipEvent event) {
        ArmorSetCache cache = (ArmorSetCache) CacheManager.getInstance().getCachedPlayer(event.getPlayer()).getCache("armor_set");
        //cache.refresh();
        Bukkit.getScheduler().runTaskLater(CrankedArmor.getInstance(), cache::refresh, 1L);
    }

    @EventHandler(priority = EventPriority.LOW)
    public void onReceiveDamage(EntityDamageByEntityEvent event) {
        Entity attacker = event.getDamager();
        Entity attacked = event.getEntity();
        if (attacked instanceof Player) {
            if (!WorldGuardUtils.canPvPInRegion(attacked.getLocation()) || !WorldGuardUtils.canPvPInRegion(attacker.getLocation())) return;
            ArmorSetCache cache = (ArmorSetCache) CacheManager.getInstance().getCachedPlayer((Player) attacked).getCache("armor_set");
            if(cache == null) return;
            if (cache.getCurrentArmorSet() == null) return;
            cache.getCurrentArmorSet().onAttacked((Player) attacked, attacker, event);

        }
    }

    @EventHandler(priority = EventPriority.LOW)
    public void onSendDamage(EntityDamageByEntityEvent event) {
        Entity attacker = event.getDamager();
        Entity attacked = event.getEntity();
        if (attacker instanceof Player) {
            if (!WorldGuardUtils.canPvPInRegion(attacked.getLocation()) || !WorldGuardUtils.canPvPInRegion(attacker.getLocation())) return;
            ArmorSetCache cache = (ArmorSetCache) CacheManager.getInstance().getCachedPlayer((Player) attacker).getCache("armor_set");
            if(cache == null) return;
            if (cache.getCurrentArmorSet() == null) return;
            cache.getCurrentArmorSet().onAttack((Player) attacker, attacked, event);
        }
    }

    @EventHandler(priority = EventPriority.LOW)
    public void checkWeaponAttacked(EntityDamageByEntityEvent event) {
        if(event.getEntity() == null) return;
        if(event.getDamager() == null) return;

        if (!(event.getEntity() instanceof Player)) return;
        Player player = (Player) event.getEntity();
        if(CrankedArmorAPI.isPlayersWeaponSameAsSet(player)) {
            ArmorSet armorSet = CrankedArmorAPI.getCurrentArmorSet(player);
            if(armorSet == null)
                return;
            if(!(armorSet instanceof Weapon))
                return;
            armorSet.onWeaponAttacked(player, event.getDamager(), event);
        }
    }

    @EventHandler(priority = EventPriority.LOW)
    public void checkWeaponAttack(EntityDamageByEntityEvent event) {
        if(event.getEntity() == null) return;
        if(event.getDamager() == null) return;
        if (!(event.getDamager() instanceof Player)) return;
        Player player = (Player) event.getDamager();
        if(CrankedArmorAPI.isPlayersWeaponSameAsSet(player)) {
            ArmorSet armorSet = CrankedArmorAPI.getCurrentArmorSet(player);
            if(armorSet == null)
                return;
            if(!(armorSet instanceof Weapon))
                return;

            armorSet.onWeaponAttack(player, event.getEntity(), event);
        }
    }

    /*
    @EventHandler(priority = EventPriority.HIGH)
    public void blockPlace(BlockPlaceEvent event) {
        if (RavagerArmorSet.antiBlockPlace.contains(event.getPlayer().getUniqueId())) {
            event.setCancelled(true);
            event.getPlayer().sendMessage(CC.translate("&9&l* RAVAGER SWORD &7[Cancelled Block Place] &9&l*"));
        }
    }

     */
}