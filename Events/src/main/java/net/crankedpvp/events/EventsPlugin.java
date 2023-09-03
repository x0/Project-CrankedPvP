package net.crankedpvp.events;

import lombok.Getter;
import me.mattstudios.mf.base.CommandBase;
import me.mattstudios.mf.base.CommandManager;
import net.crankedpvp.events.commands.AdminEventsCommand;
import net.crankedpvp.events.commands.EventsCommand;
import net.crankedpvp.events.commands.ParkourEventCommand;
import net.crankedpvp.events.commands.SumoEventCommand;
import net.crankedpvp.events.game.MiniGameManager;
import net.crankedpvp.events.game.MiniGameRegister;
import net.crankedpvp.events.inventories.EventsInventory;
import net.crankedpvp.events.listeners.KothStateChangeListener;
import net.crankedpvp.events.utils.configuration.ConfigManager;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Arrays;
import java.util.List;

@Getter
public class EventsPlugin extends JavaPlugin {

    @Getter
    private static EventsPlugin instance;

    private ConfigManager configManager;
    private MiniGameRegister miniGameRegister;
    private MiniGameManager miniGameManager;
    private CommandManager commandManager;
    private List<CommandBase> commands;

    private EventsInventory eventsInventory;

    @Override
    public void onEnable() {
        instance = this;

        this.configManager = new ConfigManager(this);
        this.configManager.setupFiles();

        this.miniGameRegister = new MiniGameRegister(this);
        this.miniGameRegister.initialize();

        this.commandManager = new CommandManager(this);

        this.miniGameManager = new MiniGameManager(this);
//        this.miniGameManager.startAutoMiniGameTask();

        this.registerCommands();

        this.eventsInventory = new EventsInventory(this);

        this.registerListeners();
    }

    @Override
    public void onDisable() {
        instance = null;
        this.getMiniGameRegister().unregisterAll();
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
                new EventsCommand(this)
        );
    }

    private void registerListeners() {
        PluginManager pluginManager = this.getServer().getPluginManager();
        pluginManager.registerEvents(new KothStateChangeListener(this), this);
    }
}
