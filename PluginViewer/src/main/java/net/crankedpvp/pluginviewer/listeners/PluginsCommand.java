package net.crankedpvp.pluginviewer.listeners;

import net.crankedpvp.pluginviewer.PluginViewerPlugin;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;

public class PluginsCommand implements Listener {

    private final PluginViewerPlugin plugin;

    public PluginsCommand(PluginViewerPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void cmdPreProcessEvent(PlayerCommandPreprocessEvent event) {
        if(event.getMessage().equals("/plugins")) {
            event.setCancelled(true);
            if(!event.getPlayer().hasPermission("*")) return;
            if(event.getPlayer().isOp()) this.plugin.getPluginViewerInventory().getUI().open(event.getPlayer());
        }
    }
}
