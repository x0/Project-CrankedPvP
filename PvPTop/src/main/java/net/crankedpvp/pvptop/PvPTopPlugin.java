package net.crankedpvp.pvptop;

import lombok.Getter;
import me.mattstudios.mf.base.CommandManager;
import net.crankedpvp.pvptop.commands.PvPTopCommand;
import net.crankedpvp.pvptop.data.PvPTopManager;
import net.crankedpvp.pvptop.inventory.PvPTopInventory;
import net.crankedpvp.pvptop.listeners.FactionDisbandCheck;
import net.crankedpvp.pvptop.listeners.PlayerDeathListener;
import net.crankedpvp.pvptop.tasks.UpdateLeaderboardTask;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

public class PvPTopPlugin extends JavaPlugin {

    @Getter
    private static PvPTopPlugin instance;

    @Getter
    private PvPTopManager pvpTopManager;

    @Getter
    private UpdateLeaderboardTask updateLeaderboardTask;

    @Getter
    private CommandManager commandManager;

    @Getter
    private PvPTopInventory pvPTopInventory;

    @Override
    public void onEnable() {
        instance = this;

        this.pvpTopManager = new PvPTopManager(this);
        this.pvpTopManager.loadAll();

        this.updateLeaderboardTask = new UpdateLeaderboardTask(this);
        this.updateLeaderboardTask.runTaskTimer(this, 6 * 20L, 10 * 60 * 20L);

        this.commandManager = new CommandManager(this);
        this.commandManager.register(new PvPTopCommand(this));

        this.pvPTopInventory = new PvPTopInventory(this);

        this.registerListeners();
    }

    private void registerListeners() {
        PluginManager pluginManager = this.getServer().getPluginManager();
        pluginManager.registerEvents(new PlayerDeathListener(this), this);
        pluginManager.registerEvents(new FactionDisbandCheck(), this);
    }

    @Override
    public void onDisable() {
        this.pvpTopManager.saveAll();
    }

    public void updateInventory() {
        this.pvPTopInventory = new PvPTopInventory(this);
    }
}
