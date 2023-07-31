package net.crankedpvp.factionlogs;

import lombok.Getter;
import net.crankedpvp.factionlogs.commands.FactionLogsCommand;
import net.crankedpvp.factionlogs.listeners.FactionListeners;
import net.crankedpvp.factionlogs.struct.LogManager;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;


@Getter
public class FactionLogsPlugin extends JavaPlugin {
    public LogManager logManager;
    private static FactionLogsPlugin instance;

    public void onEnable() {
        instance = this;
        loadListeners();
        loadCommands();
        this.logManager = new LogManager();
        this.logManager.load();
        Bukkit.getScheduler().scheduleAsyncRepeatingTask(this, () -> {
            this.logManager.save();
        }, 100L, 20 * 60 * 15);
    }

    public void onDisable() {
        this.logManager.save();
        instance = null;
    }


    public void loadListeners() {
        Bukkit.getPluginManager().registerEvents(new FactionListeners(), this);
    }

    public void loadCommands() {
        Bukkit.getPluginManager().registerEvents(new FactionLogsCommand(), this);

    }

    public static FactionLogsPlugin getInstance() {
        return instance;
    }
}
