package net.crankedpvp.tournaments;

import lombok.Getter;
import me.mattstudios.mf.base.CommandManager;
import net.crankedpvp.tournaments.commands.TournamentCommand;
import net.crankedpvp.tournaments.listeners.DeathListener;
import net.crankedpvp.tournaments.managers.ArenaManager;
import net.crankedpvp.tournaments.managers.PlayerManager;
import net.crankedpvp.tournaments.managers.TournamentManager;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

public class TournamentsPlugin extends JavaPlugin {

    @Getter
    private static TournamentsPlugin instance;

    @Getter
    private TournamentManager tournamentManager;

    private CommandManager commandManager;

    @Getter
    private PlayerManager playerManager;
    @Getter
    private ArenaManager arenaManager;

    @Override
    public void onEnable() {
        instance = this;

        this.playerManager = new PlayerManager(this);
        this.arenaManager = new ArenaManager(this);
        this.playerManager.loadAll();
        this.arenaManager.loadAll();
        this.tournamentManager = new TournamentManager(this);
        this.commandManager = new CommandManager(this);
        this.commandManager.register(new TournamentCommand(this));
        this.registerListeners(this.getServer().getPluginManager());
    }

    private void registerListeners(PluginManager pluginManager) {
        pluginManager.registerEvents(new DeathListener(this), this);
    }

    @Override
    public void onDisable() {
        this.playerManager.saveAll();
        this.arenaManager.saveAll();
    }

}
