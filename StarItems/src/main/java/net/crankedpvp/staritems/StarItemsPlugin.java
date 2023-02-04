package net.crankedpvp.staritems;

import lombok.Getter;
import me.mattstudios.mf.base.CommandManager;
import me.mattstudios.mf.base.components.TypeResult;
import net.crankedpvp.staritems.abilities.IceTrapAbility;
import net.crankedpvp.staritems.commands.GoldenKnifeCommand;
import net.crankedpvp.staritems.commands.GoldenKnifeInventoryViewCommand;
import net.crankedpvp.staritems.commands.StarItemsAdminCommand;
import net.crankedpvp.staritems.commands.StarItemsCommand;
import net.crankedpvp.staritems.inventory.StarItemsInventory;
import net.crankedpvp.staritems.listeners.*;
import net.crankedpvp.staritems.struct.StarItem;
import net.crankedpvp.staritems.struct.StarItemManager;
import net.crankedpvp.staritems.tasks.FounderStarPacketTask;
import net.crankedpvp.staritems.tasks.PrismaPacketTask;
import net.crankedpvp.staritems.tasks.ChromaPacketTask;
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

    @Getter
    private IceTrapAbility iceTrapAbility;

    @Getter
    private StarItemsInventory starItemsInventory;

    @Override
    public void onEnable() {
        instance = this;
        this.starItemManager = new StarItemManager(this);
        this.starItemManager.initialize();
        this.commandManager = new CommandManager(this);
        this.registerCommandCompletion();
        this.registerCommandParameters();
        this.commandManager.register(new StarItemsAdminCommand(this), new StarItemsCommand(this), new GoldenKnifeCommand(this), new GoldenKnifeInventoryViewCommand());
        this.registerListeners();

        new ChromaPacketTask(this).runTaskTimer(this, 20L, 20L);
        new PrismaPacketTask(this).runTaskTimer(this, 20L, 20L);
        new FounderStarPacketTask(this).runTaskTimer(this, 20L, 20L);
        new RainbowArmorTask().runTaskTimer(this, 2L, 20L);

        this.iceTrapAbility = new IceTrapAbility(this);

        this.starItemsInventory = new StarItemsInventory();
        StarItemsAPI.addItemToStarItemsUI(StarItemsAPI.buildGoldenKnife());
        StarItemsAPI.addItemToStarItemsUI(StarItemsAPI.buildHook());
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
        pluginManager.registerEvents(new PacketListeners(this), this);
        pluginManager.registerEvents(new GoldenKnifeListener(), this);
        pluginManager.registerEvents(new PacketFixListener(this), this);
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
