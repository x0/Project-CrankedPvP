package net.crankedpvp.adminitems.listeners;

import net.crankedpvp.adminitems.CrankedAdminItemsAPI;
import net.crankedpvp.adminitems.language.Language;
import net.crankedpvp.adminitems.struct.AdminItem;
import net.crankedpvp.adminitems.struct.Fishable;
import net.crankedpvp.adminitems.struct.Interactable;
import net.crankedpvp.adminitems.struct.Throwable;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.entity.Snowball;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.event.player.PlayerFishEvent;
import org.bukkit.event.player.PlayerInteractEvent;

public class AdminItemListeners implements Listener {

    @EventHandler
    public void onPlayerInteractWithAdminItem(PlayerInteractEvent event) {
        if (!CrankedAdminItemsAPI.isAdminItem(event.getItem())) return;
        event.setCancelled(true);
        if (event.getItem().getAmount() != 1) {
            Language.USE_STACKED_ADMIN_ITEM.send(event.getPlayer());
            event.getPlayer().playSound(event.getPlayer().getLocation(), Sound.VILLAGER_NO, 10f, 1.1f);
            return;
        }
        AdminItem adminItem = CrankedAdminItemsAPI.getAdminItemFromItem(event.getItem());
        if (adminItem instanceof Interactable) {
            Interactable interactable = (Interactable) adminItem;

            if (interactable.procOnClickAbility(event.getPlayer())) {
                int uses = CrankedAdminItemsAPI.getUsesFromFromItem(event.getItem());
                if (uses != -1) {
                    if (uses - 1 == 0) {
                        event.getPlayer().setItemInHand(null);
                    } else {
                        event.getPlayer().setItemInHand(CrankedAdminItemsAPI.decreaseUsesFromFromItem(event.getItem()));
                    }
                }
            } else {
                event.getPlayer().playSound(event.getPlayer().getLocation(), Sound.VILLAGER_NO, 10f, 1.1f);
            }
        }
    }

    @EventHandler
    public void onPlayerFishWithAdminItem(PlayerFishEvent event) {
        if (!CrankedAdminItemsAPI.isAdminItem(event.getPlayer().getItemInHand())) return;
        event.setCancelled(true);
        if (event.getPlayer().getItemInHand().getAmount() != 1) {
            Language.USE_STACKED_ADMIN_ITEM.send(event.getPlayer());
            event.getPlayer().playSound(event.getPlayer().getLocation(), Sound.VILLAGER_NO, 10f, 1.1f);
            return;
        }
        AdminItem adminItem = CrankedAdminItemsAPI.getAdminItemFromItem(event.getPlayer().getItemInHand());
        if (adminItem instanceof Fishable) {
            Fishable fishingItem = (Fishable) adminItem;

            if (fishingItem.procOnFishAbility(event.getPlayer(), event)) {
                int uses = CrankedAdminItemsAPI.getUsesFromFromItem(event.getPlayer().getItemInHand());
                if (uses != -1) {
                    if (uses - 1 == 0) {
                        event.getPlayer().setItemInHand(null);
                    } else {
                        event.getPlayer().setItemInHand(CrankedAdminItemsAPI.decreaseUsesFromFromItem(event.getPlayer().getItemInHand()));
                    }
                }
            } else {
                event.getPlayer().playSound(event.getPlayer().getLocation(), Sound.VILLAGER_NO, 10f, 1.1f);
            }
        }
    }

    @EventHandler
    public void onPlayerProjectileAdminItem(ProjectileHitEvent event) {
        if (!(event.getEntity().getShooter() instanceof Player)) return;
        Player shooter = (Player) event.getEntity().getShooter();

        if (!CrankedAdminItemsAPI.isAdminItem(shooter.getItemInHand())) return;
        if (shooter.getItemInHand().getAmount() != 1) {
            Language.USE_STACKED_ADMIN_ITEM.send(shooter);
            shooter.playSound(shooter.getLocation(), Sound.VILLAGER_NO, 10f, 1.1f);
            return;
        }
        AdminItem adminItem = CrankedAdminItemsAPI.getAdminItemFromItem(shooter.getItemInHand());
        if (adminItem instanceof Throwable) {
            Throwable throwable = (Throwable) adminItem;

            if (throwable.procOnProjectileHitAbility(shooter, event)) {
                int uses = CrankedAdminItemsAPI.getUsesFromFromItem(shooter.getItemInHand());
                if (uses != -1) {
                    if (uses - 1 == 0) {
                        shooter.setItemInHand(null);
                    } else {
                        shooter.setItemInHand(CrankedAdminItemsAPI.decreaseUsesFromFromItem(shooter.getItemInHand()));
                    }
                }
            } else {
                shooter.playSound(shooter.getLocation(), Sound.VILLAGER_NO, 10f, 1.1f);

            }
        }
    }

    @EventHandler
    public void onPlayerInteractSnowballAdminItem(PlayerInteractEvent e) {
        Player player = e.getPlayer();
        if (e.getAction().equals(Action.RIGHT_CLICK_AIR) || e.getAction().equals(Action.RIGHT_CLICK_BLOCK)) {
            if (!CrankedAdminItemsAPI.isAdminItem(player.getItemInHand()) && CrankedAdminItemsAPI.getAdminItemFromItem(player.getItemInHand()) instanceof Throwable) {
                e.setCancelled(true);
            }
        }
    }
}
