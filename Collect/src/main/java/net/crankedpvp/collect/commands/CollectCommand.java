package net.crankedpvp.collect.commands;

import net.crankedpvp.collect.inventories.CollectInventory;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class CollectCommand implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender sender, Command command, String s, String[] args) {
        if (!(sender instanceof Player))
            return true;


        Player player = (Player) sender;


        new CollectInventory(player).getCollectUI().open(player);
        return false;
    }
}
