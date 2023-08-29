package net.crankedpvp.underworld;

import lombok.Getter;
import me.mattstudios.mf.base.CommandManager;
import me.mattstudios.mf.base.components.TypeResult;
import net.crankedpvp.bosses.struct.Boss;
import net.crankedpvp.bosses.struct.BossRegister;
import net.crankedpvp.crankedenchants.struct.EnchantRegister;
import net.crankedpvp.crankedutils.utils.PluginUtils;
import net.crankedpvp.crankedutils.utils.serializer.location.LocationSerializerDeserializer;
import net.crankedpvp.storageutils.StorageUtils;
import net.crankedpvp.storageutils.gson.Gson;
import net.crankedpvp.storageutils.utils.ItemStackDeserializer;
import net.crankedpvp.storageutils.utils.ItemStackSerializer;
import net.crankedpvp.storageutils.utils.LocationDeserializer;
import net.crankedpvp.storageutils.utils.LocationSerializer;
import net.crankedpvp.underworld.commands.AdminUnderworldEssenceCommand;
import net.crankedpvp.underworld.commands.AdminUnderworldLevelsCommand;
import net.crankedpvp.underworld.commands.AdminWaveSpawnerCommand;
import net.crankedpvp.underworld.commands.UnderworldCommand;
import net.crankedpvp.underworld.eventmanager.calculator.EventCalculator;
import net.crankedpvp.underworld.eventmanager.listeners.ApplyGlobalBoosterListener;
import net.crankedpvp.underworld.eventmanager.listeners.ApplyPersonalBoosterListener;
import net.crankedpvp.underworld.eventmanager.listeners.ExtraDamageListener;
import net.crankedpvp.underworld.eventmanager.manager.GlobalEventManager;
import net.crankedpvp.underworld.eventmanager.manager.PlayerEventManager;
import net.crankedpvp.underworld.eventmanager.struct.EventType;
import net.crankedpvp.underworld.eventmanager.tasks.GlobalEventBroadcastTask;
import net.crankedpvp.underworld.eventmanager.tasks.GlobalEventStartTask;
import net.crankedpvp.underworld.eventmanager.tasks.EventTimerTickTask;
import net.crankedpvp.underworld.listeners.*;
import net.crankedpvp.underworld.struct.config.ConfigManager;
import net.crankedpvp.underworld.struct.enchants.*;
import net.crankedpvp.underworld.struct.gear.UnderworldGearManager;
import net.crankedpvp.underworld.struct.levels.UnderworldLevelManager;
import net.crankedpvp.underworld.struct.mobs.bosses.*;
import net.crankedpvp.underworld.struct.player.UnderworldPlayerManager;
import net.crankedpvp.underworld.struct.typeadapters.BossDeserializer;
import net.crankedpvp.underworld.struct.typeadapters.BossSerializer;
import net.crankedpvp.underworld.struct.typeadapters.UnderworldPlayerGearSerializer;
import net.crankedpvp.underworld.struct.wavespawner.WaveSpawnerManager;
import net.crankedpvp.underworld.tasks.UnderworldPlayersSaveTask;
import net.crankedpvp.underworld.tasks.WaveSpawnerHologramUpdateTask;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Animals;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Monster;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.List;

@Getter
public class UnderworldPlugin extends JavaPlugin {

    public final static String UNDERWORLD_WORLD_NAME = "world_underworld";
    public static List<Location> UNDERWORLD_SPAWN_LOCATIONS;

    @Getter
    private static UnderworldPlugin instance;

    private WaveSpawnerManager waveSpawnerManager;
    private UnderworldLevelManager underworldLevelManager;
    private UnderworldPlayerManager underworldPlayerManager;
    private CommandManager commandManager;
    private ConfigManager configManager;
    private UnderworldGearManager underworldGearManager;
    private GlobalEventManager globalEventManager;
    private PlayerEventManager playerEventManager;

    private EventCalculator eventCalculator;

    private Gson gson;

    @Override
    public void onEnable() {
        instance = this;

        BossRegister.getInstance().registerAll(new Wraith(), new Demon(), new GrimReaper(), new HellHound(), new Imp(), new Devil(), new Loki());
        EnchantRegister.getInstance().registerAll(new Collector(), new Scavenger(), new LevelUp(), new Hunter(), new Gatherer(), new Shield(), new Grace(), new Banish(), new Looter());

        this.gson = StorageUtils.getInstance()
                .getGson()
                .newBuilder()
                .registerTypeAdapter(ItemStack.class, new ItemStackDeserializer()).setLenient()
                .registerTypeAdapter(ItemStack.class, new ItemStackSerializer()).setLenient()
                .registerTypeAdapter(Location.class, new UnderworldPlayerGearSerializer()).serializeNulls().setLenient()
                .registerTypeAdapter(Boss.class, new BossSerializer()).setLenient()
                .registerTypeAdapter(Boss.class, new BossDeserializer()).setLenient()
                .registerTypeAdapter(Location.class, new LocationSerializer()).setLenient()
                .registerTypeAdapter(Location.class, new LocationDeserializer()).setLenient()
                .create();

        this.configManager = new ConfigManager(this);
        this.configManager.setupFiles();

        this.updateUnderworldWarpLocations();

                this.waveSpawnerManager = new WaveSpawnerManager(this);
        this.waveSpawnerManager.loadAll();
        this.waveSpawnerManager.loadAllHolograms();
        this.waveSpawnerManager.loadDefaultWaveSpawnerValues();

        this.underworldPlayerManager = new UnderworldPlayerManager();
        this.underworldPlayerManager.loadAll();

        this.underworldLevelManager = new UnderworldLevelManager();
        this.underworldLevelManager.loadAll();

        this.underworldGearManager = new UnderworldGearManager(this);
        this.underworldGearManager.initialisePricesAndTypes();

        this.commandManager = new CommandManager(this);
        this.registerCommandParameters();
        this.commandManager.register(new AdminWaveSpawnerCommand(this), new AdminUnderworldLevelsCommand(this), new UnderworldCommand(this), new AdminUnderworldEssenceCommand(this));

        PluginUtils.registerListeners(this,
                new WaveSpawnerListeners(this), new UnderworldPlayerListeners(this), new UnderworldMobListener(this),
                new UnderworldEnchantsListener(), new UnderworldItemListener(this), new ExtraDamageListener(this), new ApplyPersonalBoosterListener(this), new ApplyGlobalBoosterListener(this)
        );

        Bukkit.getScheduler().runTaskTimer(this, new WaveSpawnerHologramUpdateTask(this), 20L, 20L);
        Bukkit.getScheduler().runTaskTimerAsynchronously(this, new UnderworldPlayersSaveTask(this), 6000L, 6000L);

        this.globalEventManager = new GlobalEventManager();
        this.playerEventManager = new PlayerEventManager();

        this.eventCalculator = new EventCalculator(this);

        GlobalEventStartTask globalEventStartTask = new GlobalEventStartTask(this);
        globalEventStartTask.runTaskTimer(this, 30 * 20L, 60 * 60 * 20L); // 1hour

        EventTimerTickTask eventTimerTickTask = new EventTimerTickTask(this);
        eventTimerTickTask.runTaskTimer(this, 30 * 20L, 20L * 5); // 5 seconds

        GlobalEventBroadcastTask globalEventBroadcastTask = new GlobalEventBroadcastTask(this);
        globalEventBroadcastTask.runTaskTimer(this, 30 * 20L, 60 * 15 * 20L); // 15mins

        Bukkit.getScheduler().runTaskLater(this, this::removeInvalidEntities, 1L);
    }

    @Override
    public void onDisable() {
        this.waveSpawnerManager.removeAllHolograms();
        this.waveSpawnerManager.saveAll();
        this.waveSpawnerManager.purge();

        this.underworldPlayerManager.saveAll();
        this.underworldLevelManager.saveAll();

        this.removeInvalidEntities();
    }

    private void registerCommandParameters() {
        this.commandManager.getParameterHandler().register(EventType.class, argument -> {
            EventType eventType = EventType.valueOf(String.valueOf(argument).toUpperCase());
            return new TypeResult(eventType, argument);
        });
    }

    public void updateUnderworldWarpLocations() {
        List<String> underworldWarpsLocationsAsString = this.configManager.getConfig(ConfigManager.ConfigFile.SETTINGS)
                .getConfigurationSection("underworld")
                .getStringList("warps");

        UNDERWORLD_SPAWN_LOCATIONS = LocationSerializerDeserializer.deserializeArray(underworldWarpsLocationsAsString);
    }

    private void removeInvalidEntities() {
        // removes all glitched entities on reboot
        for (Entity entity : Bukkit.getWorld(UNDERWORLD_WORLD_NAME).getEntities()) {
            if (entity instanceof Monster || entity instanceof Animals) {
                entity.remove();
            }
        }
    }
}
