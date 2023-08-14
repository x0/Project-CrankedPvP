package net.crankedpvp.crankedutils.utils;

import org.bukkit.event.inventory.InventoryClickEvent;

public class InventoryClickUtils {

    public static boolean canClickItem(InventoryClickEvent event) {
        if (event.getClickedInventory() != event.getWhoClicked().getOpenInventory().getBottomInventory()) return false;
        return event.getWhoClicked().getOpenInventory().getTopInventory() == null;
    }
}
