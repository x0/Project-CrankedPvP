package net.crankedpvp.spawners;

import lombok.Getter;
import me.mattstudios.mf.base.CommandManager;
import me.mattstudios.mf.base.components.TypeResult;
import net.crankedpvp.crankedutils.utils.PluginUtils;
import net.crankedpvp.spawners.commands.*;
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
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;
import java.util.*;
import java.util.stream.Collectors;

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
    private CommandManager commandManager;

    @Override
    public void onEnable() {
        instance = this;
        this.spawnersMap = new HashMap<>();

        this.mobStackerUtils = new MobStackerUtils();

        this.languagehandler = new LanguageHandler(this);
        this.languagehandler.load();
        this.configManager = new ConfigManager(this);
        this.configManager.setupFiles();

        this.factionsTopManager = new FactionsTopManager(this);

        this.commandManager = new CommandManager(this, true);
        registerCommandParameters();
        registerCommandCompletion();
        commandManager.register(new CommandAdminFactionsTop(this), new CommandFactionsTop(this),new CommandAdminSpawner(), new CommandGiveSpawner(), new CommandSplitSpawners(), new CommandStackSpawners(), new CommandStopSpawnersPlace());

        File file = new File(this.getDataFolder() + File.separator + "data");
        if(!file.exists()) {
            file.mkdir();
        }

        Bukkit.getScheduler().runTaskLater(this, () -> {
            LoadSpawner.load();
            Bukkit.getConsoleSender().sendMessage("Finished loading spawners!");
        }, 20L);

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

    private void registerCommandParameters() {
        this.commandManager.getParameterHandler().register(EntityType.class, argument -> {
            EntityType type = EntityType.valueOf(String.valueOf(argument).toUpperCase());
            return new TypeResult(type, argument);
        });
    }

    private void registerCommandCompletion() {
        this.commandManager.getCompletionHandler().register("#entities", input -> {
            return Arrays.stream(EntityType.values()).map(EntityType::name).collect(Collectors.toList());
        });
    }
}
