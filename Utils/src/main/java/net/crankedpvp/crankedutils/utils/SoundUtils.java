package net.crankedpvp.crankedutils.utils;

import org.bukkit.Sound;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class SoundUtils {

    public static void tryPlaySuccessfulSound(CommandSender commandSender) {
        if(commandSender instanceof Player) tryPlaySuccessfulSound((Player) commandSender);
    }

    public static void tryPlayErrorSound(CommandSender commandSender) {
        if(commandSender instanceof Player) tryPlayErrorSound((Player) commandSender);
    }

    public static void tryPlaySuccessfulSound(Player player) {
        player.playSound(player.getLocation(), Sound.SUCCESSFUL_HIT, 2.0F, 2.0F);
    }

    public static void tryPlayErrorSound(Player player) {
        player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
    }

}
