package net.crankedpvp.collectors;

import lombok.Getter;
import net.crankedpvp.collectors.collector.Collector;
import net.crankedpvp.collectors.collector.CollectorManager;
import net.crankedpvp.collectors.commands.CollectorGiveCommand;
import net.crankedpvp.collectors.commands.ReloadCommand;
import net.crankedpvp.collectors.commands.RemoveCollectorCommand;
import net.crankedpvp.collectors.listeners.collectorlisteners.BlockBreakListener;
import net.crankedpvp.collectors.listeners.collectorlisteners.BlockPlaceListener;
import net.crankedpvp.collectors.listeners.collectorlisteners.PlayerInteractListener;
import net.crankedpvp.collectors.listeners.collectorlisteners.StackedMobDeathListener;
import net.crankedpvp.collectors.listeners.spawnerlisteners.SpawnerEvents;
import net.crankedpvp.collectors.tasks.CollectorWorthUpdateTask;
import net.crankedpvp.collectors.utils.SpawnerUtil;
import net.crankedpvp.collectors.utils.config.ConfigManager;
import org.bukkit.Bukkit;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;
import java.util.Objects;

public class CollectorsPlugin extends JavaPlugin {

    @Getter
    private ConfigManager configManager;
    @Getter
    private SpawnerUtil spawnerUtil;
    private final File collectorsFile = new File(this.getDataFolder(), "collectors.json");
    public static CollectorsPlugin INSTANCE;

    @Override
    public void onEnable() {
        INSTANCE = this;
        this.configManager = new ConfigManager(this);
        this.configManager.setupFiles();
        this.spawnerUtil = new SpawnerUtil();
        CollectorManager.DELEGATE.loadFromFile(collectorsFile);

        this.registerCommands();
        this.registerListeners();
        new CollectorWorthUpdateTask().runTaskTimer(this, 0L, 100L);

        Bukkit.getScheduler().runTaskLaterAsynchronously(this, () -> {
            for (Collector collector : CollectorManager.DELEGATE.collectors.values()) {
                collector.clearSpawners();
                collector.scanSpawners(Objects.requireNonNull(collector.getLocation()));
            }
            System.out.println("[Collectors] Rescanned spawners for all chunk collectors!");
        }, 140L);
        Bukkit.getScheduler().scheduleAsyncRepeatingTask(this, () -> {
            CollectorManager.DELEGATE.saveToFile(collectorsFile);
            System.out.println("[Collectors] Saved collectors!");

        },60L, 60*20);

    }

    @Override
    public void onDisable() {
        CollectorManager.DELEGATE.saveToFile(collectorsFile);
    }



    private void registerListeners() {
        PluginManager pm = getServer().getPluginManager();
        pm.registerEvents(new BlockPlaceListener(), this);
        pm.registerEvents(new BlockBreakListener(this), this);
        pm.registerEvents(new PlayerInteractListener(this), this);
        //pm.registerEvents(new SpawnerBlockPlaceListener(), this);
        //pm.registerEvents(new SpawnerBlockBreakListener(), this);
        //pm.registerEvents(new SpawnerExplodeListener(), this);
        pm.registerEvents(new StackedMobDeathListener(this), this);
        pm.registerEvents(new SpawnerEvents(), this);
    }

    private void registerCommands() {
        getCommand("c").setExecutor(new CollectorGiveCommand());
        getCommand("removecollector").setExecutor(new RemoveCollectorCommand());
        getCommand("creload").setExecutor(new ReloadCommand());
    }
}