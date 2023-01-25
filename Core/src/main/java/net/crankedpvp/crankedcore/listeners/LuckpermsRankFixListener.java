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
        if (ranks.contains("media")) {
            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + user.getUniqueId() + " parent set youtube");
        }

    }
}

