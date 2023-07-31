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

        if (ranks.contains("member") && !event.getPlayer().hasPermission("crankedcore.staffchat")) {
            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + user.getUniqueId() + " parent set explorer");
        }
        if (ranks.contains("gunner") && !event.getPlayer().hasPermission("crankedcore.staffchat")) {
            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + user.getUniqueId() + " parent set corrupt");
        }
        if (ranks.contains("quartermaster") && !event.getPlayer().hasPermission("crankedcore.staffchat")) {
            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + user.getUniqueId() + " parent set medusa");
        }
        if (ranks.contains("captain") && !event.getPlayer().hasPermission("crankedcore.staffchat")) {
            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + user.getUniqueId() + " parent set dracula");
        }
        if (ranks.contains("kraken") && !event.getPlayer().hasPermission("crankedcore.staffchat")) {
            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + user.getUniqueId() + " parent set satan");
        }
        if (ranks.contains("kraken+") && !event.getPlayer().hasPermission("crankedcore.staffchat")) {
            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + user.getUniqueId() + " parent set satan");
        }
        if (ranks.contains("media") && !event.getPlayer().hasPermission("crankedcore.staffchat")) {
            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + user.getUniqueId() + " parent set youtube");
        }

    }
}

