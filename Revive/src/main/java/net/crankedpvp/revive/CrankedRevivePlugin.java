package net.crankedpvp.revive;

import lombok.Getter;
import me.mattstudios.mf.base.CommandManager;
import me.mattstudios.mf.base.components.TypeResult;
import net.crankedpvp.crankedutils.utils.PluginUtils;
import net.crankedpvp.revive.commands.ReviveCommand;
import net.crankedpvp.revive.listeners.PlayerDeathListener;
import net.crankedpvp.revive.managers.ReviveManager;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.plugin.java.JavaPlugin;

@Getter
public class CrankedRevivePlugin extends JavaPlugin {
    @Getter
    public static CrankedRevivePlugin instance;
    private ReviveManager reviveManager;
    private CommandManager commandManager;

    public void onEnable() {
        instance = this;
        this.reviveManager = new ReviveManager();
        this.reviveManager.loadAll();
        this.commandManager = new CommandManager(this, true);
        registerCommandParameters();
        commandManager.register(new ReviveCommand());
        PluginUtils.registerListeners(this, new PlayerDeathListener());
        Bukkit.getScheduler().scheduleAsyncRepeatingTask(this, () -> {
            System.out.println("[Revive] Started auto saving revive logs");
            this.reviveManager.saveAll();
            System.out.println("[Revive] Finished auto saving revive logs");

        }, 60L, 10 * 20 * 60);
    }

    private void registerCommandParameters() {
        this.commandManager.getParameterHandler().register(OfflinePlayer.class, argument -> {
            OfflinePlayer offlinePlayer = Bukkit.getOfflinePlayer((String) argument);
            return new TypeResult(offlinePlayer, argument);
        });
    }

    public void onDisable() {
        this.reviveManager.saveAll();
        instance = null;
    }
}
