package net.crankedpvp.itemfilter;

import lombok.Getter;
import net.crankedpvp.itemfilter.command.Commandfilter;
import net.crankedpvp.itemfilter.data.FilterManager;
import net.crankedpvp.itemfilter.listeners.GlobalListener;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.ArrayList;
import java.util.List;

@Getter
public class ItemFilterPlugin extends JavaPlugin {

    @Getter
    private static ItemFilterPlugin instance;
    private FilterManager filterManager;

    @Override
    public void onEnable() {
        saveDefaultConfig();
        instance = this;

        filterManager = new FilterManager(this);
        filterManager.loadAll();

        Bukkit.getPluginManager().registerEvents(new GlobalListener(), this);
        getCommand("filter").setExecutor(new Commandfilter());
    }

    @Override
    public void onDisable() {
        filterManager.saveAll();
        instance = null;
    }


    public static String color(String input) {
        return ChatColor.translateAlternateColorCodes('&', input);
    }

    public static List<String> colorList(List<String> inputList) {
        List<String> output = new ArrayList<>();
        for(String input : inputList)
        output.add(ChatColor.translateAlternateColorCodes('&', input));

        return output;
    }

    public void reloadFiles() {
        reloadConfig();
    }
}
