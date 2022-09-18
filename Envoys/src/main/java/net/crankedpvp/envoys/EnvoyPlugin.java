package net.crankedpvp.envoys;

import lombok.Getter;
import me.mattstudios.mf.base.CommandManager;
import net.crankedpvp.envoys.commands.EnvoyCommand;
import org.bukkit.plugin.java.JavaPlugin;

public class EnvoyPlugin extends JavaPlugin {

    @Getter
    private CommandManager commandManager;

    @Override
    public void onEnable() {

        this.commandManager = new CommandManager(this);
        this.commandManager.register(new EnvoyCommand(this));
    }
}
