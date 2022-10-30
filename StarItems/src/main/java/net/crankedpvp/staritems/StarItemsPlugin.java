package net.crankedpvp.staritems;

import lombok.Getter;
import me.mattstudios.mf.base.CommandManager;
import me.mattstudios.mf.base.components.TypeResult;
import net.crankedpvp.staritems.commands.StarItemsCommand;
import net.crankedpvp.staritems.listeners.ApplyStarItemListener;
import net.crankedpvp.staritems.listeners.PlayerListener;
import net.crankedpvp.staritems.struct.StarItem;
import net.crankedpvp.staritems.struct.StarItemRegister;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Arrays;
import java.util.stream.Collectors;

public class StarItemsPlugin extends JavaPlugin {

    public static String prefix = "&d&lStar Items &8➥ ";

    @Getter
    private StarItemRegister starItemRegister;
    @Getter
    private CommandManager commandManager;

    @Override
    public void onEnable() {
        this.starItemRegister = new StarItemRegister(this);
        this.starItemRegister.initialize();
        this.commandManager = new CommandManager(this);
        this.registerCommandCompletion();
        this.registerCommandParameters();
        this.commandManager.register(new StarItemsCommand(this));
        this.registerListeners();
    }

    @Override
    public void onDisable() {
    }

    private void registerListeners() {
        PluginManager pluginManager = this.getServer().getPluginManager();
        pluginManager.registerEvents(new PlayerListener(this), this);
        pluginManager.registerEvents(new ApplyStarItemListener(this), this);
    }


    private void registerCommandParameters() {
        this.commandManager.getParameterHandler().register(StarItem.class, argument -> {
            StarItem armorSet = this.starItemRegister.getStarItemFromID(this.starItemRegister.getStarItemIDFromName(String.valueOf(argument)));
            return new TypeResult(armorSet, argument);
        });
    }

    private void registerCommandCompletion() {
        this.commandManager.getCompletionHandler().register("#staritems", input -> this.starItemRegister.getStarItems().stream().map(StarItem::getID).collect(Collectors.toList()));
        this.commandManager.getCompletionHandler().register("#boolean", input -> Arrays.asList("true", "false"));
    }

}
