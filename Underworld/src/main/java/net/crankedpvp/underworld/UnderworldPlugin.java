package net.crankedpvp.underworld;

import lombok.Getter;
import me.mattstudios.mf.base.CommandManager;
import net.crankedpvp.crankedutils.utils.PluginUtils;
import net.crankedpvp.underworld.commands.AdminCommand;
import net.crankedpvp.underworld.listeners.WaveSpawnerListeners;
import net.crankedpvp.underworld.struct.WaveSpawnerManager;
import org.bukkit.plugin.java.JavaPlugin;

@Getter
public class UnderworldPlugin extends JavaPlugin {

    @Getter
    private static UnderworldPlugin instance;

    private WaveSpawnerManager waveSpawnerManager;
    private CommandManager commandManager;

    @Override
    public void onEnable() {
        instance = this;

        this.waveSpawnerManager = new WaveSpawnerManager(this);
        this.waveSpawnerManager.loadAll();

        this.commandManager = new CommandManager(this);
        this.commandManager.register(new AdminCommand(this));

        PluginUtils.registerListeners(this, new WaveSpawnerListeners(this));
    }

    @Override
    public void onDisable() {
        this.waveSpawnerManager.removeAllHolograms();
        this.waveSpawnerManager.saveAll();
    }
}
