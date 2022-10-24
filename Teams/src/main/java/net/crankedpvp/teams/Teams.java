package net.crankedpvp.teams;

import lombok.Getter;
import me.mattstudios.mf.base.CommandManager;
import net.crankedpvp.teams.commands.TeamCommand;
import net.crankedpvp.teams.listeners.PlayerDisconnectListener;
import net.crankedpvp.teams.struct.TeamManager;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

public class Teams extends JavaPlugin {

    @Getter
    private static Teams instance;

    @Getter
    private TeamManager teamManager;

    @Override
    public void onEnable() {
        instance = this;
        this.teamManager = new TeamManager(this);

        CommandManager commandManager = new CommandManager(this);
        commandManager.register(new TeamCommand(this));

        PluginManager pluginManager = this.getServer().getPluginManager();
        pluginManager.registerEvents(new PlayerDisconnectListener(this), this);
    }


    @Override
    public void onDisable() {
        this.teamManager.getTeams().clear();
        instance = null;
    }
}
