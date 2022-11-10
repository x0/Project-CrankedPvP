package net.crankedpvp.crankedcore.commands;

import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedcore.items.IceWandItem;
import net.crankedpvp.crankedcore.items.SandWandItem;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Command("sandwand")
public class SandWandCommand extends CommandBase {

    @Default
    @WrongUsage("&cUsage: /sandwand <uses> [player]")
    @Permission("cranked.admin")
    public void onCommand(CommandSender sender, Integer uses, @Completion("#players") @Optional Player player) {
        if (player != null) {
            player.getInventory().addItem(SandWandItem.createSandWand(uses));
            return;
        }

        if (sender instanceof Player) {
            ((Player) sender).getInventory().addItem(SandWandItem.createSandWand(uses));
        }
    }
}
