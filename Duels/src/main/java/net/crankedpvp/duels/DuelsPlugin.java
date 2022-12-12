package net.crankedpvp.duels;

import lombok.Getter;
import me.mattstudios.mf.base.CommandManager;
import net.crankedpvp.duels.commands.DuelCommand;
import net.crankedpvp.duels.listeners.DamageListener;
import net.crankedpvp.duels.listeners.DisableCommandListener;
import net.crankedpvp.duels.listeners.PlayerDeathListener;
import net.crankedpvp.duels.listeners.PlayerDisconnectListener;
import net.crankedpvp.duels.struct.ArenaRegister;
import net.crankedpvp.duels.struct.DuelManager;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

public class DuelsPlugin extends JavaPlugin {

    @Getter
    private static DuelsPlugin instance;

    @Getter
    private DuelManager duelManager;

    @Getter
    private ArenaRegister arenaRegister;

    @Override
    public void onEnable() {
        instance = this;
        this.duelManager = new DuelManager(this);
        this.arenaRegister = new ArenaRegister(this);
        this.arenaRegister.loadAll();

        CommandManager commandManager = new CommandManager(this);
        commandManager.register(new DuelCommand(this));

        registerListeners();
    }

    @Override
    public void onDisable() {
        this.arenaRegister.saveAll();
    }

    private void registerListeners() {
        PluginManager pluginManager = this.getServer().getPluginManager();
        pluginManager.registerEvents(new PlayerDeathListener(this), this);
        pluginManager.registerEvents(new PlayerDisconnectListener(this), this);
        pluginManager.registerEvents(new DisableCommandListener(this), this);
        pluginManager.registerEvents(new DamageListener(this), this);
    }

}
