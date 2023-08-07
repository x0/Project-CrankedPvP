package net.crankedpvp.monthlycrates;

import lombok.Getter;
import me.mattstudios.mf.base.CommandManager;
import me.mattstudios.mf.base.components.TypeResult;
import net.crankedpvp.monthlycrates.commands.MonthlyCrateCommand;
import net.crankedpvp.monthlycrates.commands.ViewCrateOpenCommand;
import net.crankedpvp.monthlycrates.listeners.MonthlyCrateListener;
import net.crankedpvp.monthlycrates.managers.MonthlyCrateManager;
import net.crankedpvp.monthlycrates.struct.LootType;
import net.crankedpvp.monthlycrates.struct.MonthlyCrate;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.stream.Collectors;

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
        this.registerCommandCompletion();
        this.commandManager.register(new MonthlyCrateCommand(this));
        this.commandManager.register(new ViewCrateOpenCommand(this));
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

    public void registerCommandCompletion() {
        this.commandManager.getCompletionHandler().register("#monthlycrates", input -> this.monthlyCrateManager.getMonthlyCrates().values()
                .stream().map(MonthlyCrate::getId).collect(Collectors.toList()));
    }

    @Override
    public void onDisable() {
        instance = null;
        this.monthlyCrateManager = null;
        this.commandManager = null;
    }


}
