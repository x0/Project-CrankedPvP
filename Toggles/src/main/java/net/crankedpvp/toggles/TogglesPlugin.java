package net.crankedpvp.toggles;

import lombok.Getter;
import me.mattstudios.mf.base.CommandManager;
import net.crankedpvp.toggles.commands.*;
import org.bukkit.plugin.java.JavaPlugin;

public class TogglesPlugin extends JavaPlugin {

    @Getter
    private static TogglesPlugin instance;

    private CommandManager commandManager;

    @Override
    public void onEnable() {
        instance = this;

        this.commandManager = new CommandManager(this);
        this.commandManager.register(new ToggleCommand());
        this.commandManager.register(new ToggleKillTitleCommand());
        this.commandManager.register(new ToggleFactionLandCommand());
        this.commandManager.register(new ToggleInventoryClearCommand());
        this.commandManager.register(new ToggleBossDeathMessagesCommand());
    }

    @Override
    public void onDisable() {

    }

}
