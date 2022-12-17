package net.crankedpvp.tournaments;

import lombok.Getter;
import me.mattstudios.mf.base.CommandManager;
import net.crankedpvp.tournaments.commands.TournamentCommand;
import net.crankedpvp.tournaments.managers.ArenaManager;
import net.crankedpvp.tournaments.managers.PlayerManager;
import net.crankedpvp.tournaments.managers.TournamentManager;
import org.bukkit.plugin.java.JavaPlugin;

public class CrankedTournaments extends JavaPlugin {

    @Getter
    private static CrankedTournaments instance;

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

        this.tournamentManager = new TournamentManager(this);
        this.playerManager = new PlayerManager(this);
        this.arenaManager = new ArenaManager(this);
        this.playerManager.loadAll();
        this.arenaManager.loadAll();
        this.commandManager = new CommandManager(this);
        this.commandManager.register(new TournamentCommand(this));
    }

    @Override
    public void onDisable() {
        this.playerManager.saveAll();
        this.arenaManager.loadAll();
    }

}
