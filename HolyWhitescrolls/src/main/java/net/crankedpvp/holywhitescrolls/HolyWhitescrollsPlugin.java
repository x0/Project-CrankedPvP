package net.crankedpvp.holywhitescrolls;

import lombok.Getter;
import me.mattstudios.mf.base.CommandManager;
import net.crankedpvp.holywhitescrolls.commands.HolyWhitescrollCommand;
import net.crankedpvp.holywhitescrolls.listeners.ApplyHolyWhitescroll;
import net.crankedpvp.holywhitescrolls.listeners.PlayerDeathListener;
import net.crankedpvp.holywhitescrolls.struct.CustomItemBuilder;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

public class HolyWhitescrollsPlugin extends JavaPlugin {

    @Getter
    private CustomItemBuilder customItemBuilder;

    @Override
    public void onEnable() {

        this.customItemBuilder = new CustomItemBuilder();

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
