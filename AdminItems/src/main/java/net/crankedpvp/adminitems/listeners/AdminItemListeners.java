package net.crankedpvp.adminitems.listeners;

import net.crankedpvp.adminitems.CrankedAdminItemsAPI;
import net.crankedpvp.adminitems.language.Language;
import net.crankedpvp.adminitems.struct.AdminItem;
import org.apache.commons.codec.language.bm.Lang;
import org.bukkit.Sound;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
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

        if (adminItem.procAbility(event.getPlayer())) {
            int uses = CrankedAdminItemsAPI.getUsesFromFromItem(event.getItem());
            if (uses != -1) {
                if (uses -1 == 0) {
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
