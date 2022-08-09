package net.crankedpvp.itemfilter.command;

import java.util.Iterator;

import net.crankedpvp.itemfilter.ItemFilterPlugin;
import net.crankedpvp.itemfilter.data.FilterUser;
import net.crankedpvp.itemfilter.utils.MainInventory;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class Commandfilter
        implements CommandExecutor {

    public boolean onCommand(CommandSender sender, Command paramCommand, String paramString, String[] args) {
        Object localObject1;
        Object localObject2;
        if ((sender instanceof Player)) {
            Player player = (Player) sender;
            if (args.length == 1) {
                if (args[0].equalsIgnoreCase("edit")) {
                    MainInventory.getInstance().mainInventory(player);
                    return true;
                }
                if (args[0].equalsIgnoreCase("toggle")) {
                    FilterUser filterUser = ItemFilterPlugin.getInstance().getFilterManager().getFilterUser(player.getUniqueId());
                    if (filterUser.isEnabled()) {

                        filterUser.setEnabled(false);

                        for (localObject1 = ItemFilterPlugin.getInstance().getConfig().getStringList("messages.item-filter-disable").iterator(); ((Iterator) localObject1).hasNext(); ) {
                            localObject2 = (String) ((Iterator) localObject1).next();
                            sender.sendMessage(ItemFilterPlugin.color((String) localObject2));
                        }
                        return true;
                    } else {
                        filterUser.setEnabled(true);
                        for (localObject1 = ItemFilterPlugin.getInstance().getConfig().getStringList("messages.item-filter-enable").iterator(); ((Iterator) localObject1).hasNext(); ) {
                            localObject2 = (String) ((Iterator) localObject1).next();
                            sender.sendMessage(ItemFilterPlugin.color((String) localObject2));
                        }
                        return true;
                    }
                }
                if (sender.hasPermission("itemfilter.admin")) {
                    if (args[0].equalsIgnoreCase("reload")) {
                        ItemFilterPlugin.getInstance().reloadConfig();
                        for (localObject1 = ItemFilterPlugin.getInstance().getConfig().getStringList("messages.item-filter-reload").iterator(); ((Iterator) localObject1).hasNext(); ) {
                            localObject2 = (String) ((Iterator) localObject1).next();
                            sender.sendMessage(ItemFilterPlugin.color((String) localObject2));
                        }
                        return true;
                    }
                } else {
                    for (localObject1 = ItemFilterPlugin.getInstance().getConfig().getStringList("messages.item-filter-no-permission").iterator(); ((Iterator) localObject1).hasNext(); ) {
                        localObject2 = (String) ((Iterator) localObject1).next();
                        sender.sendMessage(ItemFilterPlugin.color((String) localObject2));
                    }
                    return true;
                }


                for (localObject1 = ItemFilterPlugin.getInstance().getConfig().getStringList("messages.item-filter-usage").iterator(); ((Iterator) localObject1).hasNext(); ) {
                    localObject2 = (String) ((Iterator) localObject1).next();
                    sender.sendMessage(ItemFilterPlugin.color((String) localObject2));
                }
            }
        }
        return false;
    }
}