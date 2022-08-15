package net.crankedpvp.shards;

import lombok.Getter;
import lombok.Setter;
import me.mattstudios.mf.base.CommandManager;
import net.crankedpvp.shards.commands.ShardsAdminCommand;
import net.crankedpvp.shards.commands.ShardsCommand;
import net.crankedpvp.shards.managers.ShardsManager;
import net.crankedpvp.shards.language.LanguageHandler;
import net.crankedpvp.shards.managers.ShardsShopManager;
import net.crankedpvp.shards.utils.ConfigManager;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

@Getter
@Setter
public class ShardsPlugin extends JavaPlugin {
    @Getter
    private static ShardsPlugin instance;
    private ShardsManager shardsManager;
    private LanguageHandler languageHandler;
    private CommandManager commandManager;
    private ShardsShopManager shardsShopManager;
    private ConfigManager configManager;
    private ShardsAPI shardsAPI;



    @Override
    public void onEnable() {
        instance = this;
        this.shardsManager = new ShardsManager(this);
        shardsManager.onEnable();
        this.commandManager = new CommandManager(this);
        commandManager.register(new ShardsCommand(this), new ShardsAdminCommand());
        this.languageHandler = new LanguageHandler(this);
        languageHandler.load();
        this.configManager = new ConfigManager(this);
        configManager.setupFiles();
        this.shardsShopManager = new ShardsShopManager(this);
        Bukkit.getScheduler().scheduleAsyncRepeatingTask(this, ()-> {
            System.out.println("[Shards] Started auto saving");
            shardsManager.saveAll();
            System.out.println("[Shards] Finished auto saving");
        }, 60L, 5*20*60);
    }

    @Override
    public void onDisable() {
        shardsManager.saveAll();
        shardsShopManager.save(this);
        instance = null;
    }
}
