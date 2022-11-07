package net.crankedpvp.wildpvp;

import me.mattstudios.mf.base.CommandManager;
import net.crankedpvp.wildpvp.combattag.CombatTagManager;
import net.crankedpvp.wildpvp.commands.CageMatchCommand;
import net.crankedpvp.wildpvp.factions.FactionsManager;
import net.crankedpvp.wildpvp.immune.ImmuneManager;
import net.crankedpvp.wildpvp.listeners.*;
import net.crankedpvp.wildpvp.playerdata.PlayerDataManager;
import net.crankedpvp.wildpvp.tasks.MatchesTask;
import net.crankedpvp.wildpvp.wildpvp.CageMatchManager;
import net.crankedpvp.wildpvp.worldguard.WorldGuardManager;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;

public class CagePvPPlugin extends JavaPlugin {
    private static CagePvPPlugin instance;

    private FileConfiguration configLoad;

    private CageMatchManager cageMatchManager;

    private PlayerDataManager playerDataManager;

    private WorldGuardManager worldGuardManager;

    private FactionsManager factionsManager;

    private ImmuneManager immuneManager;

    private CombatTagManager combatTagManager;


    public void onEnable() {
        instance = this;
        saveDefaultConfig();
        this.configLoad = YamlConfiguration.loadConfiguration(new File(getDataFolder(), "config.yml"));
        this.cageMatchManager = new CageMatchManager(this);
        this.playerDataManager = new PlayerDataManager();
        this.factionsManager = new FactionsManager();
        this.immuneManager = new ImmuneManager(this);
        this.combatTagManager = new CombatTagManager();
        this.worldGuardManager = new WorldGuardManager();
        (new MatchesTask(this)).runTaskTimerAsynchronously(this, 0L, 20L);
        PluginManager pluginManager = getServer().getPluginManager();
        pluginManager.registerEvents(new JoinListener(this), this);
        pluginManager.registerEvents(new QuitListener(this), this);
        pluginManager.registerEvents(new MoveListener(this), this);
        pluginManager.registerEvents(new ItemListener(this), this);
        pluginManager.registerEvents(new DeathListener(this), this);
        pluginManager.registerEvents(new BlockListeners(this), this);
        pluginManager.registerEvents(new PotionListener(this), this);
        pluginManager.registerEvents(new EntityListener(this), this);
        pluginManager.registerEvents(new VehicleListener(this), this);
        pluginManager.registerEvents(new FactionListener(this), this);
        pluginManager.registerEvents(new CommandListener(this), this);
        pluginManager.registerEvents(new InteractListener(this), this);
        pluginManager.registerEvents(new TeleportListener(this), this);
        CommandManager commandManager = new CommandManager(this);
        commandManager.register(new CageMatchCommand(this));
    }

    public void onDisable() {
        if (this.cageMatchManager != null)
            this.cageMatchManager.onDisable();
    }

    public FileConfiguration getConfig() {
        return this.configLoad;
    }

    public void reloadConfig() {
        this.configLoad = YamlConfiguration.loadConfiguration(new File(getDataFolder(), "config.yml"));
    }

    public CageMatchManager getWildPvPManager() {
        return this.cageMatchManager;
    }

    public PlayerDataManager getPlayerDataManager() {
        return this.playerDataManager;
    }

    public WorldGuardManager getWorldGuardManager() {
        return this.worldGuardManager;
    }

    public FactionsManager getFactionsManager() {
        return this.factionsManager;
    }


    public ImmuneManager getImmuneManager() {
        return this.immuneManager;
    }

    public static CagePvPPlugin getInstance() {
        return instance;
    }

    public CombatTagManager getCombatTagManager() {
        return this.combatTagManager;
    }

}
