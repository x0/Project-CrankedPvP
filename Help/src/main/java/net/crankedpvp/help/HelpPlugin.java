package net.crankedpvp.help;

import lombok.Getter;
import me.mattstudios.mf.base.CommandManager;
import net.crankedpvp.help.commands.HelpCommand;
import net.crankedpvp.help.struct.InventoryManager;
import org.bukkit.plugin.java.JavaPlugin;

public class HelpPlugin extends JavaPlugin {

    @Getter
    private static HelpPlugin instance;

    @Getter
    private InventoryManager inventoryManager;

    @Override
    public void onEnable() {
        instance = this;

        CommandManager commandManager = new CommandManager(this);
        commandManager.register(new HelpCommand(this));

        this.inventoryManager = new InventoryManager(this);
        this.inventoryManager.initializeInventories();
    }
}
