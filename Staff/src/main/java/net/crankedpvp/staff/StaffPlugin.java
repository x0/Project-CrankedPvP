package net.crankedpvp.staff;

import lombok.Getter;
import me.mattstudios.mf.base.CommandManager;
import net.crankedpvp.staff.commands.StaffModeCommand;
import net.crankedpvp.staff.listeners.DisableEventsListener;
import net.crankedpvp.staff.listeners.VanishToggleListener;
import net.crankedpvp.staff.struct.StaffManager;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

public class StaffPlugin extends JavaPlugin {

    @Getter
    private static StaffPlugin instance;

    @Getter
    private StaffManager staffManager;


    @Override
    public void onEnable() {
        instance = this;
        this.staffManager = new StaffManager(this);

        CommandManager commandManager = new CommandManager(this);
        commandManager.register(new StaffModeCommand(this));
        this.registerListeners();
    }

    @Override
    public void onDisable() {

    }

    private void registerListeners() {
        PluginManager pluginManager = this.getServer().getPluginManager();
        pluginManager.registerEvents(new VanishToggleListener(this), this);
        pluginManager.registerEvents(new DisableEventsListener(this), this);
    }
}
