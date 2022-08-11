package net.crankedpvp.shards;

import lombok.Getter;
import lombok.Setter;
import me.mattstudios.mf.base.CommandManager;
import net.crankedpvp.shards.commands.ShardsAdminCommand;
import net.crankedpvp.shards.commands.ShardsCommand;
import net.crankedpvp.shards.managers.ShardsManager;
import net.crankedpvp.shards.language.LanguageHandler;
import net.crankedpvp.shards.managers.ShardsShopManager;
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

    @Override
    public void onEnable() {
        instance = this;
        this.shardsManager = new ShardsManager(this);
        shardsManager.onEnable();
        this.commandManager = new CommandManager(this);
        commandManager.register(new ShardsCommand(this), new ShardsAdminCommand());
        this.languageHandler = new LanguageHandler(this);
        languageHandler.load();
        this.shardsShopManager = new ShardsShopManager();
        Bukkit.getScheduler().scheduleAsyncRepeatingTask(this, ()-> {
            System.out.println("[Shards] Started auto saving");
            shardsManager.saveAll();
            System.out.println("[Shards] Finished auto saving");
        }, 60L, 5*20*60);
    }

    @Override
    public void onDisable() {
        shardsManager.saveAll();
        instance = null;
    }
}
