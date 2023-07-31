package net.crankedpvp.staff;

import lombok.Getter;
import me.mattstudios.mf.base.CommandManager;
import net.crankedpvp.staff.commands.*;
import net.crankedpvp.staff.listeners.*;
import net.crankedpvp.staff.managers.FreezeManager;
import net.crankedpvp.staff.managers.GhostMuteManager;
import net.crankedpvp.staff.managers.ReportManager;
import net.crankedpvp.staff.managers.StaffManager;
import net.crankedpvp.staff.tasks.FreezeTeleportTask;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

public class StaffPlugin extends JavaPlugin {

    public static String prefix = "&a&lStaff &8➥ ";

    @Getter
    private static StaffPlugin instance;

    @Getter
    private StaffManager staffManager;

    @Getter
    private FreezeManager freezeManager;

    @Getter
    private GhostMuteManager ghostMuteManager;

    @Getter
    private ReportManager reportManager;

    private FreezeTeleportTask teleportTask;

    @Override
    public void onEnable() {
        instance = this;
        this.staffManager = new StaffManager(this);
        this.freezeManager = new FreezeManager(this);
        this.reportManager = new ReportManager(this);
        this.ghostMuteManager = new GhostMuteManager(this);
        this.reportManager.loadAll();

        CommandManager commandManager = new CommandManager(this);
        commandManager.register(new StaffModeCommand(this));
        commandManager.register(new FreezeCommand(this));
        commandManager.register(new ReportCommand(this));
        commandManager.register(new ViewReportsCommand(this));
        commandManager.register(new GhostMuteCommand(this));
        this.registerListeners();

        this.teleportTask = new FreezeTeleportTask(this);
        this.teleportTask.runTaskTimer(this, 80L, 20L);
    }

    @Override
    public void onDisable() {
        this.staffManager.getPlayersInStaffMode().forEach((player, staffMode) -> staffMode.removePlayerFromStaffMode());
        this.reportManager.saveAll();
    }

    private void registerListeners() {
        PluginManager pluginManager = this.getServer().getPluginManager();
        pluginManager.registerEvents(new VanishToggleListener(this), this);
        pluginManager.registerEvents(new RandomTeleportListener(this), this);
        pluginManager.registerEvents(new PlayerListener(this), this);
        pluginManager.registerEvents(new PlayerKickListener(this), this);
        pluginManager.registerEvents(new PlayerQuitListener(this), this);
        pluginManager.registerEvents(new FreezeListener(this), this);
        pluginManager.registerEvents(new StaffJoinListener(this), this);
        //pluginManager.registerEvents(new PlayerChatListener(this), this);
    }
}
