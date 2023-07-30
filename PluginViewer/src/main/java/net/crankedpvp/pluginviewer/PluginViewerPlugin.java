package net.crankedpvp.pluginviewer;

import lombok.Getter;
import net.crankedpvp.pluginviewer.inventory.PluginViewerInventory;
import net.crankedpvp.pluginviewer.listeners.PluginsCommand;
import org.bukkit.plugin.java.JavaPlugin;

public class PluginViewerPlugin extends JavaPlugin {

    @Getter
    private PluginViewerInventory pluginViewerInventory;

    @Override
    public void onEnable() {
       this.pluginViewerInventory = new PluginViewerInventory(this);
       this.getServer().getScheduler().runTaskLater(this, () -> this.getServer().getPluginManager().registerEvents(new PluginsCommand(this), this), 5 * 20L);
    }

}
