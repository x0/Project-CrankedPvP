package net.crankedpvp.grindingsword;

import lombok.Getter;
import me.mattstudios.mf.base.CommandManager;
import net.crankedpvp.grindingsword.cache.CacheStorage;
import net.crankedpvp.grindingsword.commands.GrindingSwordCommand;
import net.crankedpvp.grindingsword.listeners.GrindingSwordDeathListener;
import net.crankedpvp.grindingsword.listeners.OpenSwordInventoryListener;
import net.crankedpvp.grindingsword.struct.EnchantRegister;
import net.crankedpvp.grindingsword.tasks.GrindingRewardsTask;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

public class GrindingSwordPlugin extends JavaPlugin {

    @Getter
    private static GrindingSwordPlugin instance;

    @Getter
    private CacheStorage cacheStorage;

    private CommandManager commandManager;
    @Getter
    private EnchantRegister enchantRegister;

    @Override
    public void onEnable() {
        instance = this;

        this.cacheStorage = new CacheStorage();
        this.commandManager = new CommandManager(this);
        this.commandManager.register(new GrindingSwordCommand());

        this.enchantRegister = new EnchantRegister(this);
        this.enchantRegister.initialize();

        this.registerListeners();

        GrindingRewardsTask grindingRewardsTask = new GrindingRewardsTask();
        grindingRewardsTask.runTaskTimer(this, 40L, 15 * 20L);
    }

    private void registerListeners() {

        PluginManager pluginManager = this.getServer().getPluginManager();
        pluginManager.registerEvents(new OpenSwordInventoryListener(this), this);
        pluginManager.registerEvents(new GrindingSwordDeathListener(), this);
    }
}
