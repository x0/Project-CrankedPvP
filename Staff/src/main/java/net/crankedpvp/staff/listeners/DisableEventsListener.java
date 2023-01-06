package net.crankedpvp.staff.listeners;

import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.staff.StaffPlugin;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.player.PlayerPickupItemEvent;

public class DisableEventsListener implements Listener {

    private final StaffPlugin plugin;
    public DisableEventsListener(StaffPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void stopInventoryClick(InventoryClickEvent event) {
        if(event.getWhoClicked() == null) return;
        if(!(event.getWhoClicked() instanceof Player)) return;
        Player player = (Player) event.getWhoClicked();
        if(!this.plugin.getStaffManager().isPlayerInStaffMode(player)) return;
        event.setCancelled(true);
        player.sendMessage(CC.translate(StaffPlugin.prefix + "&cYou cannot pursue this action while in staff mode"));
    }

    @EventHandler
    public void onPickup(PlayerPickupItemEvent event) {
        if(event.getPlayer() == null) return;
        if(event.getItem() == null) return;
        Player player = event.getPlayer();
        if(!this.plugin.getStaffManager().isPlayerInStaffMode(player)) return;
        event.setCancelled(true);
        player.sendMessage(CC.translate(StaffPlugin.prefix + "&cYou cannot pickup items while in staff mode"));
    }
}
