package net.crankedpvp.adminitems.listeners;

import net.crankedpvp.adminitems.CrankedAdminItemsAPI;
import net.crankedpvp.adminitems.struct.AdminItem;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;

public class AdminItemListeners implements Listener {

    @EventHandler
    public void onPlayerInteractWithAdminItem(PlayerInteractEvent event) {
        if (!CrankedAdminItemsAPI.isAdminItem(event.getItem())) return;

        AdminItem pet = CrankedAdminItemsAPI.getAdminItemFromItem(event.getItem());

        pet.procAbility(event.getPlayer());
        event.setCancelled(true);
        //Remove from hand
    }
}
