package net.crankedpvp.duels;

import lombok.Getter;
import me.mattstudios.mf.base.CommandManager;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.duels.commands.DuelCommand;
import net.crankedpvp.duels.listeners.*;
import net.crankedpvp.duels.struct.*;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

public class DuelsPlugin extends JavaPlugin {

    @Getter
    private static DuelsPlugin instance;

    @Getter
    private DuelManager duelManager;

    @Getter
    private ArenaRegister arenaRegister;

    @Getter
    private DuelPlayerHandler duelPlayerHandler;

    @Override
    public void onEnable() {
        instance = this;
        this.duelManager = new DuelManager(this);
        this.arenaRegister = new ArenaRegister(this);
        this.arenaRegister.loadAll();

        this.duelPlayerHandler = new DuelPlayerHandler(this);
        CommandManager commandManager = new CommandManager(this);
        commandManager.register(new DuelCommand(this));

        registerListeners();
    }

    @Override
    public void onDisable() {
        this.arenaRegister.saveAll();
        for(DuelMatch duelMatch : this.duelManager.getDuelMatches()) {
            if(duelMatch.getDuelStatus() != DuelStatus.ACTIVE) continue;
            for(Player duelPlayer : duelMatch.getAllPlayers()) {
                duelPlayer.teleport(Bukkit.getWorld("world").getSpawnLocation(), PlayerTeleportEvent.TeleportCause.UNKNOWN);
                duelPlayer.sendMessage(CC.translate("&cYour duel match has been forcefully "));
            }
        }
    }

    private void registerListeners() {
        PluginManager pluginManager = this.getServer().getPluginManager();
        pluginManager.registerEvents(new PlayerDeathListener(this), this);
        pluginManager.registerEvents(new PlayerDisconnectListener(this), this);
        pluginManager.registerEvents(new DamageListener(this), this);
        pluginManager.registerEvents(new PlayerListener(), this);
    }

}
