package net.crankedpvp.hubcore;

import lombok.Getter;
import net.crankedpvp.hubcore.listeners.NoDamageListener;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

public class HubCore extends JavaPlugin {
    @Getter
    private static HubCore instance;
    private PluginManager pluginManager;
    public void onEnable() {
        instance = this;
        this.pluginManager = this.getServer().getPluginManager();
        pluginManager.registerEvents(new NoDamageListener(), this);
    }

    public void onDisable() {
        instance = null;
    }
}
