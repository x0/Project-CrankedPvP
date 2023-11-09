package net.crankedpvp.events;

import com.massivecraft.factions.Factions;
import lombok.Getter;
import me.mattstudios.mf.base.CommandBase;
import me.mattstudios.mf.base.CommandManager;
import net.crankedpvp.events.commands.*;
import net.crankedpvp.events.game.MiniGameManager;
import net.crankedpvp.events.game.MiniGameRegister;
import net.crankedpvp.events.inventories.CerberusInventory;
import net.crankedpvp.events.inventories.CitadelInventory;
import net.crankedpvp.events.inventories.EventsInventory;
import net.crankedpvp.events.inventories.WarpKothInventory;
import net.crankedpvp.events.listeners.CerberusDeathListener;
import net.crankedpvp.events.listeners.KothStateChangeListener;
import net.crankedpvp.events.listeners.PlayerDeathListener;
import net.crankedpvp.events.listeners.PlayerTeleportListener;
import net.crankedpvp.events.managers.CerberusManager;
import net.crankedpvp.events.managers.CitadelManager;
import net.crankedpvp.events.managers.WarpKothManager;
import net.crankedpvp.events.tasks.UpdateNextCerberusTimerTask;
import net.crankedpvp.events.tasks.UpdateNextCitadelTimerTask;
import net.crankedpvp.events.tasks.UpdateNextWarpKothTimerTask;
import net.crankedpvp.events.utils.configuration.ConfigManager;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Arrays;
import java.util.Calendar;
import java.util.List;
import java.util.TimeZone;

@Getter
public class EventsPlugin extends JavaPlugin {

    public final static String WARP_KOTH_WORLD_NAME = "world_the_end";

    @Getter
    private static EventsPlugin instance;

    private ConfigManager configManager;
    private MiniGameRegister miniGameRegister;
    private MiniGameManager miniGameManager;
    private CommandManager commandManager;
    private List<CommandBase> commands;

    private EventsInventory eventsInventory;

    private WarpKothInventory warpKothInventory;
    private CitadelInventory citadelInventory;
    private CerberusInventory cerberusInventory;

    private CitadelManager citadelManager;
    private WarpKothManager warpKothManager;
    private CerberusManager cerberusManager;

    @Override
    public void onEnable() {
        instance = this;

        saveDefaultConfig();

        this.configManager = new ConfigManager(this);
        this.configManager.setupFiles();

        this.miniGameRegister = new MiniGameRegister(this);
        this.miniGameRegister.initialize();

        this.commandManager = new CommandManager(this);

        this.miniGameManager = new MiniGameManager(this);
//        this.miniGameManager.startAutoMiniGameTask();

        this.registerCommands();
        this.registerListeners();

        this.setupSavagesEvents();

    }

    private void setupSavagesEvents() {

        this.citadelManager = new CitadelManager(this);
        this.warpKothManager = new WarpKothManager(this);
        this.cerberusManager = new CerberusManager(this);

        this.citadelInventory = new CitadelInventory(this);
        this.warpKothInventory = new WarpKothInventory(this);
        this.cerberusInventory = new CerberusInventory(this);

        this.eventsInventory = new EventsInventory(this);

        this.citadelManager.setLastFactionCaptured(Factions.getInstance().getFactionById(this.getConfig().getString("CITADEL_LAST_WON")));
        this.warpKothManager.setLastFactionCaptured(Factions.getInstance().getFactionById(this.getConfig().getString("WARP_KOTH_LAST_WON")));
        this.cerberusManager.setLastFactionCaptured(Factions.getInstance().getFactionById(this.getConfig().getString("CERBERUS_LAST_WON")));

        new UpdateNextCitadelTimerTask(this).runTaskTimer(this, 40L, 20L);
        new UpdateNextWarpKothTimerTask(this).runTaskTimer(this, 40L, 20L);
        new UpdateNextCerberusTimerTask(this).runTaskTimer(this, 40L, 20L);

    }

    @Override
    public void onDisable() {
        instance = null;
        this.getMiniGameRegister().unregisterAll();

        this.getConfig().set("CITADEL_LAST_WON", this.citadelManager.getLastFactionCaptured().getId());
        this.getConfig().set("WARP_KOTH_LAST_WON", this.warpKothManager.getLastFactionCaptured().getId());
        this.getConfig().set("CERBERUS_LAST_WON", this.cerberusManager.getLastFactionCaptured().getId());
        this.saveConfig();
    }

    private void registerCommands() {
        this.initNewCommands();
        this.commands.forEach(command -> this.commandManager.register(command));
    }

    public void initNewCommands() {
        this.commands = Arrays.asList(
                new AdminEventsCommand(this),
                new ParkourEventCommand(this),
                new SumoEventCommand(this),
                new EventsCommand(this),
                new CitadelCommand(this),
                new WarpKothCommand(this),
                new CerberusCommand(this)
        );
    }

    private void registerListeners() {
        PluginManager pluginManager = this.getServer().getPluginManager();
        pluginManager.registerEvents(new KothStateChangeListener(this), this);
        pluginManager.registerEvents(new PlayerDeathListener(this), this);
        pluginManager.registerEvents(new PlayerTeleportListener(this), this);
        pluginManager.registerEvents(new CerberusDeathListener(this), this);
    }


    public long getTimeUntilNextCitadel() {
        return (getNextCitadel() - System.currentTimeMillis()) - 1000;
    }

    public long getTimeUntilNextWarpKoth() {
        return (getNextWarpKoth() - System.currentTimeMillis()) - 1000;
    }

    public long getTimeUntilNextCerberus() {
        return (getNextCerberus() - System.currentTimeMillis()) - 1000;
    }

    private long getNextCitadel() {
        Calendar nextCitadel = Calendar.getInstance(TimeZone.getTimeZone("America/New_York"));
        nextCitadel.set(Calendar.DAY_OF_WEEK, Calendar.SATURDAY);
        nextCitadel.set(Calendar.HOUR_OF_DAY, 16);
        Calendar now = Calendar.getInstance(TimeZone.getTimeZone("America/New_York"));
        if((now.get(Calendar.DAY_OF_WEEK) == Calendar.SATURDAY && now.get(Calendar.HOUR_OF_DAY) > 16)) {
            nextCitadel.add(Calendar.DAY_OF_WEEK, 7);
        }
        nextCitadel.set(Calendar.MINUTE, 0);
        nextCitadel.set(Calendar.SECOND, 0);
        return nextCitadel.getTimeInMillis();
    }

    private long getNextWarpKoth() {
        Calendar nextCitadel = Calendar.getInstance(TimeZone.getTimeZone("America/New_York"));
        nextCitadel.set(Calendar.MINUTE, 0);
        nextCitadel.set(Calendar.SECOND, 0);

        Calendar current = Calendar.getInstance(TimeZone.getTimeZone("America/New_York"));
        if(current.get(Calendar.HOUR_OF_DAY) < 6) {
            nextCitadel.set(Calendar.HOUR_OF_DAY, 6);
        } else if(current.get(Calendar.HOUR_OF_DAY) < 12) {
            nextCitadel.set(Calendar.HOUR_OF_DAY, 12);
        } else if(current.get(Calendar.HOUR_OF_DAY) < 18) {
            nextCitadel.set(Calendar.HOUR_OF_DAY, 18);
        } else {
            nextCitadel.add(Calendar.DAY_OF_MONTH, 1);
            nextCitadel.set(Calendar.HOUR_OF_DAY, 0);
        }
        return nextCitadel.getTimeInMillis();
    }

    private long getNextCerberus() {
        Calendar nextCerberus = Calendar.getInstance(TimeZone.getTimeZone("America/New_York"));
        nextCerberus.set(Calendar.MINUTE, 0);
        nextCerberus.set(Calendar.SECOND, 0);

        Calendar current = Calendar.getInstance(TimeZone.getTimeZone("America/New_York"));
        if(current.get(Calendar.HOUR_OF_DAY) < 3) {
            nextCerberus.set(Calendar.HOUR_OF_DAY, 3);
        } else if(current.get(Calendar.HOUR_OF_DAY) < 9) {
            nextCerberus.set(Calendar.HOUR_OF_DAY, 9);
        } else if(current.get(Calendar.HOUR_OF_DAY) < 15) {
            nextCerberus.set(Calendar.HOUR_OF_DAY, 15);
        } else if(current.get(Calendar.HOUR_OF_DAY) <= 21) {
            nextCerberus.set(Calendar.HOUR_OF_DAY, 21);
        } else {
            nextCerberus.set(Calendar.HOUR_OF_DAY, 21);
            return ( nextCerberus.getTimeInMillis() + (21600*1000));
        }
        return nextCerberus.getTimeInMillis();
    }
}
