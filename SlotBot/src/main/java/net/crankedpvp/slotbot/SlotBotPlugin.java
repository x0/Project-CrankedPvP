package net.crankedpvp.slotbot;

import lombok.Getter;
import me.mattstudios.mf.base.CommandManager;
import net.crankedpvp.slotbot.commands.SlotBotCommand;
import org.bukkit.plugin.java.JavaPlugin;

public class SlotBotPlugin extends JavaPlugin {

    @Getter
    private static SlotBotPlugin instance;

    @Override
    public void onEnable() {

        instance = this;

        CommandManager commandManager = new CommandManager(this);
        commandManager.register(new SlotBotCommand(this));
        SlotBotAPI.updateHashMap();

    }

    @Override
    public void onDisable() {
        saveConfig();
    }

}
