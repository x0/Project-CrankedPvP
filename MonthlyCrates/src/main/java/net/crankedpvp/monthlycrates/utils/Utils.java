package net.crankedpvp.monthlycrates.utils;

import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

public class Utils {
    public static String fixColor(String string) {
        return ChatColor.translateAlternateColorCodes('&', string);
    }

    public static boolean hasAvaliableSlot(Player player, int amount){
        int amountOpen = 0;
        Inventory inv = player.getInventory();
        for (ItemStack item : inv.getContents()) {
            if(item == null) {
                amountOpen += 1;
            }
        }
        return amountOpen >= amount;
    }

}
