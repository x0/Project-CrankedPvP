package net.crankedpvp.crankedcore.listeners;

import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.Material;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.inventory.InventoryPickupItemEvent;
import org.bukkit.event.inventory.InventoryType;

public class AntiHopperListener implements Listener {
    @EventHandler
    public void onBlockPlace(BlockPlaceEvent e) {
        if(e.getBlock().getType() == Material.HOPPER) {
            e.getPlayer().sendMessage(CC.Red + "You cannot place hoppers!");
            e.setCancelled(true);
        }
    }

    @EventHandler
    public void disablePickup(InventoryPickupItemEvent e) {
        if (e.getInventory().getType() != InventoryType.HOPPER) {
            return;
        }
        if (e.getInventory().getType() == InventoryType.HOPPER) {
            e.setCancelled(true);
        }
    }
}
