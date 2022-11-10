package net.crankedpvp.crankedcore.commands;

import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedcore.items.IceWandItem;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Command("icewand")
public class IceWandCommand extends CommandBase {

    @Default
    @WrongUsage("&cUsage: /icewand <radius> <uses> [player]")
    @Permission("cranked.admin")
    public void onCommand(CommandSender sender, Integer radius, Integer uses, @Completion("#players") @Optional Player player) {
        if (player != null) {
            player.getInventory().addItem(IceWandItem.createItem(radius, uses));
            return;
        }

        if (sender instanceof Player) {
            ((Player) sender).getInventory().addItem(IceWandItem.createItem(radius, uses));
        }
    }
}
