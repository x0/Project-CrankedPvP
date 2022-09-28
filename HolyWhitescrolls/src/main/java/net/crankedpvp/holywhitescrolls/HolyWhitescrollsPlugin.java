package net.crankedpvp.holywhitescrolls;

import me.mattstudios.mf.base.CommandManager;
import net.crankedpvp.holywhitescrolls.commands.HolyWhitescrollCommand;
import net.crankedpvp.holywhitescrolls.listeners.ApplyHolyWhitescroll;
import net.crankedpvp.holywhitescrolls.listeners.PlayerDeathListener;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

public class HolyWhitescrollsPlugin extends JavaPlugin {

    @Override
    public void onEnable() {

        CommandManager commandManager = new CommandManager(this);
        commandManager.register(new HolyWhitescrollCommand(this));

        PluginManager pluginManager = this.getServer().getPluginManager();
        pluginManager.registerEvents(new ApplyHolyWhitescroll(this), this);
        pluginManager.registerEvents(new PlayerDeathListener(this), this);

    }

    @Override
    public void onDisable() {
    }

}
