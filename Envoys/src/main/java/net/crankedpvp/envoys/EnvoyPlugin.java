package net.crankedpvp.envoys;

import lombok.Getter;
import me.mattstudios.mf.base.CommandManager;
import net.crankedpvp.envoys.commands.AdminEnvoyCommand;
import net.crankedpvp.envoys.commands.EnvoyCommand;
import net.crankedpvp.envoys.listeners.AddCrateLocationListener;
import net.crankedpvp.envoys.listeners.OpenEnvoyCrateListener;
import net.crankedpvp.envoys.struct.EnvoyManager;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.concurrent.ThreadLocalRandom;

public class EnvoyPlugin extends JavaPlugin {

    @Getter
    private EnvoyManager envoyManager;

    @Getter
    private CommandManager commandManager;

    @Override
    public void onEnable() {

        this.registerListeners(this.getServer().getPluginManager());
        this.registerLocationsFromConfig();
        this.commandManager = new CommandManager(this);
        this.commandManager.register(new EnvoyCommand(this));
        this.commandManager.register(new AdminEnvoyCommand(this));
        this.envoyManager = new EnvoyManager(this);
        this.getServer().getScheduler().runTaskLater(this, () -> this.envoyManager.startEnvoyEvent(), 20L * 60 * ThreadLocalRandom.current().nextInt(25, 35));
    }

    @Override
    public void onDisable() {
        this.saveLocationsToConfig();
    }

    private void registerListeners(PluginManager pluginManager) {
        pluginManager.registerEvents(new AddCrateLocationListener(this), this);
        pluginManager.registerEvents(new OpenEnvoyCrateListener(this), this);
    }

    private void saveLocationsToConfig() {
    }

    private void registerLocationsFromConfig() {
    }
}
