package net.crankedpvp.crankedutils.utils;

import org.bukkit.Sound;
import org.bukkit.entity.Player;

public class MessageUtils {

    public static void sendSuccessMessage(Player player, String message) {
        sendSuccessMessage(player, message, true);
    }

    public static void sendSuccessMessage(Player player, String message, boolean sound) {
        player.sendMessage(CC.translate("&a&l(!) " + message));
        if(sound) player.playSound(player.getLocation(), Sound.SUCCESSFUL_HIT, 2.0F, 2.0F);
    }

    public static void sendErrorMessage(Player player, String message) {
        sendErrorMessage(player, message, true);
    }

    public static void sendErrorMessage(Player player, String message, boolean sound) {
        player.sendMessage(CC.translate("&c&l(!) " + message));
        if(sound) player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
    }
}
