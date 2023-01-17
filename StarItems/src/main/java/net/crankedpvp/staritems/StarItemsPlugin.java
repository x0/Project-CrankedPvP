package net.crankedpvp.staritems;

import lombok.Getter;
import me.mattstudios.mf.base.CommandManager;
import me.mattstudios.mf.base.components.TypeResult;
import net.crankedpvp.staritems.commands.StarItemsAdminCommand;
import net.crankedpvp.staritems.commands.StarItemsCommand;
import net.crankedpvp.staritems.listeners.ApplyStarItemExtractorListener;
import net.crankedpvp.staritems.listeners.ApplyStarItemListener;
import net.crankedpvp.staritems.listeners.PlayerListener;
import net.crankedpvp.staritems.listeners.PotionAddListener;
import net.crankedpvp.staritems.struct.StarItem;
import net.crankedpvp.staritems.struct.StarItemManager;
import net.crankedpvp.staritems.tasks.ChromaPacketTask;
import net.crankedpvp.staritems.tasks.BonanzaPacketTask;
import net.crankedpvp.staritems.tasks.RainbowArmorTask;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Arrays;
import java.util.stream.Collectors;

public class StarItemsPlugin extends JavaPlugin {

    @Getter
    private static StarItemsPlugin instance;

    public static String prefix = "&d&lStar Items &8➥ ";

    @Getter
    private StarItemManager starItemManager;
    @Getter
    private CommandManager commandManager;

    @Override
    public void onEnable() {
        instance = this;
        this.starItemManager = new StarItemManager(this);
        this.starItemManager.initialize();
        this.commandManager = new CommandManager(this);
        this.registerCommandCompletion();
        this.registerCommandParameters();
        this.commandManager.register(new StarItemsAdminCommand(this), new StarItemsCommand(this));
        this.registerListeners();

        new ChromaPacketTask(this).runTaskTimer(this, 60L, 6L);
        new BonanzaPacketTask(this).runTaskTimer(this, 60L, 6L);
        new RainbowArmorTask().runTaskTimer(this, 2L, 6L);
    }

    @Override
    public void onDisable() {

    }

    private void registerListeners() {
        PluginManager pluginManager = this.getServer().getPluginManager();
        pluginManager.registerEvents(new PlayerListener(this), this);
        pluginManager.registerEvents(new ApplyStarItemListener(this), this);
        pluginManager.registerEvents(new PotionAddListener(), this);
        pluginManager.registerEvents(new ApplyStarItemExtractorListener(this), this);
    }


    private void registerCommandParameters() {
        this.commandManager.getParameterHandler().register(StarItem.class, argument -> {
            StarItem armorSet = this.starItemManager.getStarItemFromID(this.starItemManager.getStarItemIDFromName(String.valueOf(argument)));
            return new TypeResult(armorSet, argument);
        });
    }

    private void registerCommandCompletion() {
        this.commandManager.getCompletionHandler().register("#staritems", input -> this.starItemManager.getStarItems().stream().map(StarItem::getID).collect(Collectors.toList()));
        this.commandManager.getCompletionHandler().register("#boolean", input -> Arrays.asList("true", "false"));
    }

}
