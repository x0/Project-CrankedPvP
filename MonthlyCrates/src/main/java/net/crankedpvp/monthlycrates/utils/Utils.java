package net.crankedpvp.monthlycrates.utils;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

public class Utils {
    public static String fixColor(String string) {
        return ChatColor.translateAlternateColorCodes('&', string);
    }

    public static String locationToString(Location location) {
        return location.getWorld().getName() + "," + location.getX() + "," + location.getY() + ","  + location.getZ();
    }

    public static Location getLocationFromString(String string) {
        String[] arg = string.split(",");
        double[] parsed = new double[3];
        for (int a = 0; a < 3; a++) {
            parsed[a] = Double.parseDouble(arg[a+1]);
        }

        return new Location(Bukkit.getWorld(arg[0]), parsed[0], parsed[1], parsed[2]);
    }

    public static String getProperCase(String text) {
        StringBuilder sb = new StringBuilder(text.length());
        char[] charArray = text.toLowerCase().toCharArray();
        charArray[0] = Character.toUpperCase(charArray[0]);
        sb.append(new String(charArray));
        return sb.toString().trim();
    }

    public static String fixName(String string) {
        StringBuilder fixedString = new StringBuilder();
        for(String string2 : string.split("_")) {
            fixedString.append(Utils.getProperCase(string2)).append(" ");
        }
        return fixedString.substring(0, fixedString.length() -1);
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

    public static void playSound(Player player, Sound sound) {
        player.playSound(player.getLocation(), sound, 2.0F, 2.0F);
    }
}
