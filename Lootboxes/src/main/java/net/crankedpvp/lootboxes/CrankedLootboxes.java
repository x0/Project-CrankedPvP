package net.crankedpvp.lootboxes;

import lombok.Getter;
import me.mattstudios.mf.base.CommandManager;
import net.crankedpvp.lootboxes.commands.LootboxCommand;
import net.crankedpvp.lootboxes.language.FileHandler;
import net.crankedpvp.lootboxes.listeners.OpenLootboxListener;
import net.crankedpvp.lootboxes.listeners.PreviewLootboxListener;
import net.crankedpvp.lootboxes.struct.LootboxManager;
import net.crankedpvp.lootboxes.struct.LootboxRegister;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

public class CrankedLootboxes extends JavaPlugin {

    @Getter
    private static CrankedLootboxes instance;

    @Getter
    private LootboxRegister lootboxRegister;

    @Getter
    private LootboxManager lootboxManager;

    @Getter
    private CommandManager commandManager;

    @Getter
    private FileHandler fileHandler;

    @Override
    public void onEnable() {

        instance = this;

        this.commandManager = new CommandManager(this);
        this.commandManager.register(new LootboxCommand(this));

        this.fileHandler = new FileHandler(this);
        this.fileHandler.load();

        this.lootboxRegister = new LootboxRegister(this);
        this.lootboxManager = new LootboxManager(this);


        this.lootboxRegister.clearLootboxMap();
        this.lootboxManager.createDefaultConfig("-example", 6);
        this.lootboxManager.initializeAll();

        this.registerListeners();

    }

    private void registerListeners() {
        PluginManager pluginManager = this.getServer().getPluginManager();
        pluginManager.registerEvents(new OpenLootboxListener(this), this);
        pluginManager.registerEvents(new PreviewLootboxListener(this), this);
    }

}
