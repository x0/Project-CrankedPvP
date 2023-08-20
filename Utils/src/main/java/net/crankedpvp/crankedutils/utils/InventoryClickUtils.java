package net.crankedpvp.crankedutils.utils;

import org.bukkit.event.inventory.InventoryClickEvent;

public class InventoryClickUtils {

    public static boolean canClickItem(InventoryClickEvent event) {
        //if (event.getClickedInventory() == null) return false;
        //if (event.getClickedInventory() == event.get)
        //return event.getClickedInventory().getType() == InventoryType.PLAYER;
        //if (event.getClickedInventory() != event.getWhoClicked().getOpenInventory().getBottomInventory()) return false;
        //return event.getWhoClicked().getOpenInventory().getTopInventory() == null;
        //return (event.getClickedInventory() == event.getView().getBottomInventory()) || (event.getView().getTopInventory() instanceof CraftingInventory && event.getWhoClicked().getOpenInventory().getTopInventory() == null);
        return (event.getClickedInventory() == event.getView().getBottomInventory());
    }
}
