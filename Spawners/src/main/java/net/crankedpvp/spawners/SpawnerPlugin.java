package net.crankedpvp.spawners;

import lombok.Getter;
import net.crankedpvp.crankedutils.utils.PluginUtils;
import net.crankedpvp.spawners.configs.LoadSpawner;
import net.crankedpvp.spawners.data.spawners.SpawnerData;
import net.crankedpvp.spawners.language.LanguageHandler;
import net.crankedpvp.spawners.listeners.*;
import net.crankedpvp.spawners.struct.ftop.FactionsTopManager;
import net.crankedpvp.spawners.struct.ftop.RecalculationTask;
import net.crankedpvp.spawners.utils.ConfigManager;
import net.crankedpvp.spawners.utils.MobStackerUtils;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Getter
public class SpawnerPlugin extends JavaPlugin {

    @Getter
    private static SpawnerPlugin instance;

    @Getter
    public static List<Player> coolDownSpawnerPlace = new ArrayList<>();

    private LanguageHandler languagehandler;
    private ConfigManager configManager;
    private FactionsTopManager factionsTopManager;
    private Map<Location, SpawnerData> spawnersMap;
    private MobStackerUtils mobStackerUtils;

    @Override
    public void onEnable() {
        instance = this;
        this.spawnersMap = new HashMap<>();

        this.mobStackerUtils = new MobStackerUtils();

        this.languagehandler = new LanguageHandler(this);
        this.languagehandler.load();

        this.configManager = new ConfigManager(this);
        this.configManager.setupFiles();

        Bukkit.getScheduler().runTaskLater(this, () -> {
            LoadSpawner.load();
            Bukkit.getConsoleSender().sendMessage("Finished loading spawners!");
        }, 40L);

        this.factionsTopManager = new FactionsTopManager(this);
        new RecalculationTask(this).runTaskTimerAsynchronously(this, 100L, 18000L);

        this.registerListeners();
    }

    @Override
    public void onDisable() {
        instance = null;
    }

    public void registerListeners() {
        PluginUtils.registerListeners(this,
                new SpawnerBreakListener(),
                new CombineSpawnersInventoryListener(),
                new EntityStackerListener(this),
                new MobSpawnerListener(this),
                new FtopCommandListener(this)
        );
    }
}
