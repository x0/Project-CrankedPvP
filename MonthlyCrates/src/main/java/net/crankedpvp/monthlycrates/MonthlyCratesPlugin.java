package net.crankedpvp.monthlycrates;

import lombok.Getter;
import net.crankedpvp.monthlycrates.commands.MonthlyCrateCommand;
import net.crankedpvp.monthlycrates.listeners.MonthlyCrateListener;
import net.crankedpvp.monthlycrates.managers.MonthlyCrateManager;
import net.crankedpvp.monthlycrates.struct.LootType;
import me.mattstudios.mf.base.CommandManager;
import me.mattstudios.mf.base.components.TypeResult;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

public class MonthlyCratesPlugin extends JavaPlugin {

    @Getter
    private static MonthlyCratesPlugin instance;

    @Getter
    private MonthlyCrateManager monthlyCrateManager;

    @Getter
    private CommandManager commandManager;

    @Override
    public void onEnable() {

        instance = this;
        this.monthlyCrateManager = new MonthlyCrateManager(this);
        this.monthlyCrateManager.createDefaultConfig("-example");
        this.monthlyCrateManager.initializeAll();

        this.commandManager = new CommandManager(this);
        this.registerCommandParameters();
        this.commandManager.register(new MonthlyCrateCommand(this));

        this.registerListeners();


    }

    private void registerListeners() {
        PluginManager pluginManager = this.getServer().getPluginManager();
        pluginManager.registerEvents(new MonthlyCrateListener(this), this);
    }


    private void registerCommandParameters() {
        this.commandManager.getParameterHandler().register(LootType.class, argument -> {
            LootType lootType = LootType.valueOf(String.valueOf(argument).toUpperCase());
            return new TypeResult(lootType, argument);
        });
    }

    @Override
    public void onDisable() {

        instance = null;

    }
}
