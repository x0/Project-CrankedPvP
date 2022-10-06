package net.crankedpvp.help;

import me.mattstudios.mf.base.CommandManager;
import net.crankedpvp.help.commands.AdminHelpCommand;
import net.crankedpvp.help.commands.AdminItemsCommand;
import net.crankedpvp.help.commands.HelpCommand;
import org.bukkit.plugin.java.JavaPlugin;

public class HelpPlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        CommandManager commandManager = new CommandManager(this);
        commandManager.register(new HelpCommand(this));
        commandManager.register(new AdminHelpCommand(this));
        commandManager.register(new AdminItemsCommand(this));
    }
}
