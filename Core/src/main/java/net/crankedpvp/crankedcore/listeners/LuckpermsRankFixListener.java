package net.crankedpvp.crankedcore.listeners;

import net.crankedpvp.crankedutils.utils.LuckpermUtils;
import net.luckperms.api.model.user.User;
import net.luckperms.api.node.NodeType;
import net.luckperms.api.node.types.InheritanceNode;
import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

import java.util.List;
import java.util.stream.Collectors;

public class LuckpermsRankFixListener implements Listener {
    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        User user = LuckpermUtils.getLpUser(event.getPlayer());
        List<String> ranks = user.getNodes(NodeType.INHERITANCE).stream()
                .map(InheritanceNode::getGroupName)
                .collect(Collectors.toList());

        if (ranks.contains("explorer") && !event.getPlayer().hasPermission("crankedcore.staffchat")) {
            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + user.getUniqueId() + " parent set member");
        }
        if (ranks.contains("corrupt") && !event.getPlayer().hasPermission("crankedcore.staffchat")) {
            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + user.getUniqueId() + " parent set gunner");
        }
        if (ranks.contains("medusa") && !event.getPlayer().hasPermission("crankedcore.staffchat")) {
            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + user.getUniqueId() + " parent set quartermaster");
        }
        if (ranks.contains("dracula") && !event.getPlayer().hasPermission("crankedcore.staffchat")) {
            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + user.getUniqueId() + " parent set captain");
        }
        if (ranks.contains("satan") && !event.getPlayer().hasPermission("crankedcore.staffchat")) {
            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + user.getUniqueId() + " parent set kraken");
        }
        if (ranks.contains("media") && !event.getPlayer().hasPermission("crankedcore.staffchat")) {
            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + user.getUniqueId() + " parent set youtube");
        }

    }
}

