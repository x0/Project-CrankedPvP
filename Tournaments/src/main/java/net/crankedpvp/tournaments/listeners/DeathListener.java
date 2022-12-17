package net.crankedpvp.tournaments.listeners;

import net.crankedpvp.tournaments.CrankedTournaments;
import net.crankedpvp.tournaments.TournamentsAPI;
import net.crankedpvp.tournaments.managers.TournamentManager;
import net.crankedpvp.tournaments.struct.TournamentPlayer;
import net.crankedpvp.tournaments.struct.TournamentTeam;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;

public class DeathListener implements Listener {

    private CrankedTournaments plugin;
    private TournamentManager tournamentManager;
    public DeathListener(CrankedTournaments plugin) {
        this.plugin = plugin;
        this.tournamentManager = plugin.getTournamentManager();
    }

    @EventHandler
    public void deathHandler(PlayerDeathEvent event) {
        if(event.getEntity() == null) return;
        if(event.getEntity().getKiller() == null) return;

        Player victim = event.getEntity();
        Player attacker = event.getEntity().getKiller();

        TournamentTeam victimTeam = TournamentsAPI.getTournamentTeamFromPlayer(victim);
        TournamentTeam attackerTeam = TournamentsAPI.getTournamentTeamFromPlayer(attacker);

        TournamentPlayer victimTournamentPlayer = victimTeam.getTournamentPlayer(victim);
        TournamentPlayer attackerTournamentPlayer = attackerTeam.getTournamentPlayer(attacker);

        victimTournamentPlayer.kill();

        if(!victimTeam.hasPlayerAlive()) {
            victimTeam.lose();
            attackerTeam.win();
            this.tournamentManager.putNextPlayersInArena();
            return;
        }


    }
}
