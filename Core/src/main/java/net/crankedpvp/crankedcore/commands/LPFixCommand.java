package net.crankedpvp.crankedcore.commands;

import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedutils.utils.LuckpermUtils;
import net.luckperms.api.LuckPermsProvider;
import net.luckperms.api.model.user.User;
import net.luckperms.api.node.NodeType;
import net.luckperms.api.node.types.InheritanceNode;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;

import java.util.List;
import java.util.stream.Collectors;

@Command("lpfix")
public class LPFixCommand extends CommandBase {
    @Default
    public void onDefault(CommandSender sender) {
        for (User user : LuckPermsProvider.get().ge().getLoadedUsers()) {
            System.out.println("Updating rank for " + user.getUniqueId());
            List<String> ranks = user.getNodes(NodeType.INHERITANCE).stream()
                    .map(InheritanceNode::getGroupName)
                    .collect(Collectors.toList());

            if (ranks.contains("explorer")) {
                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + user.getUniqueId() + " parent set member");
            }
            if (ranks.contains("corrupt")) {
                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + user.getUniqueId() + " parent set gunner");
            }
            if (ranks.contains("medusa")) {
                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + user.getUniqueId() + " parent set quartermaster");
            }
            if (ranks.contains("dracula")) {
                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + user.getUniqueId() + " parent set captain");
            }
            if (ranks.contains("satan")) {
                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + user.getUniqueId() + " parent set kraken");
            }

        }
    }
}
