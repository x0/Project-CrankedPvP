package net.crankedpvp.crankedcore.listeners;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryOpenEvent;
import org.bukkit.event.inventory.InventoryType;

public class AntiVillagerTradeListener implements Listener {
    @EventHandler
    public void onTrade(InventoryOpenEvent e){
        if(e.getInventory().getType() == InventoryType.MERCHANT){
            e.setCancelled(true);
        }
    }
}
