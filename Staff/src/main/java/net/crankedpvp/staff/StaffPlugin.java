package net.crankedpvp.staff;

import lombok.Getter;
import me.mattstudios.mf.base.CommandManager;
import net.crankedpvp.staff.commands.StaffModeCommand;
import net.crankedpvp.staff.listeners.*;
import net.crankedpvp.staff.struct.StaffManager;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

public class StaffPlugin extends JavaPlugin {

    public static String prefix = "&a&lStaff &8➥ ";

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
        this.staffManager.getPlayersInStaffMode().forEach((player, staffMode) -> staffMode.removePlayerFromStaffMode());
    }

    private void registerListeners() {
        PluginManager pluginManager = this.getServer().getPluginManager();
        pluginManager.registerEvents(new VanishToggleListener(this), this);
        pluginManager.registerEvents(new RandomTeleportListener(this), this);
        pluginManager.registerEvents(new DisableEventsListener(this), this);
        pluginManager.registerEvents(new PlayerKickListener(this), this);
        pluginManager.registerEvents(new PlayerQuitListener(this), this);
    }
}
