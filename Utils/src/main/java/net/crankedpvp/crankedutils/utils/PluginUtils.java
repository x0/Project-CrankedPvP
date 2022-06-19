package net.crankedpvp.crankedutils.utils;

import org.bukkit.Bukkit;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;

public class PluginUtils {
    public static void registerListeners(JavaPlugin plugin, Listener... listeners) {
        for(Listener listener : listeners)
            Bukkit.getPluginManager().registerEvents(listener, plugin);
    }
}
