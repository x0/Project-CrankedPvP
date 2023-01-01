package net.crankedpvp.tournaments.listeners;

import net.crankedpvp.tournaments.TournamentsPlugin;
import net.crankedpvp.tournaments.TournamentsAPI;
import net.crankedpvp.tournaments.managers.TournamentManager;
import net.crankedpvp.tournaments.struct.TournamentPlayer;
import net.crankedpvp.tournaments.struct.TournamentTeam;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;

public class DeathListener implements Listener {

    private TournamentsPlugin plugin;
    private TournamentManager tournamentManager;
    public DeathListener(TournamentsPlugin plugin) {
        this.plugin = plugin;
        this.tournamentManager = plugin.getTournamentManager();
    }

    @EventHandler
    public void deathHandler(PlayerDeathEvent event) {
        if(event.getEntity() == null) return;
        if(event.getEntity().getKiller() == null) return;

        Player victim = event.getEntity();
        Player attacker = event.getEntity().getKiller();

        System.out.println("here");

        if(!TournamentsAPI.isPlayerInTournament(victim)) return;
        System.out.println("here 1");
        if(!TournamentsAPI.isPlayerInTournament(attacker)) return;
        System.out.println("here 2");

        TournamentTeam victimTeam = TournamentsAPI.getTournamentTeamFromPlayer(victim);
        TournamentTeam attackerTeam = TournamentsAPI.getTournamentTeamFromPlayer(attacker);

        System.out.println("here 3");

        TournamentPlayer victimTournamentPlayer = victimTeam.getTournamentPlayer(victim);
        TournamentPlayer attackerTournamentPlayer = attackerTeam.getTournamentPlayer(attacker);

        System.out.println("here 4");

        victimTournamentPlayer.kill();

        System.out.println("here 5");
        if(!victimTeam.hasPlayerAlive()) {
            System.out.println("here 6");
            victimTeam.lose();
            attackerTeam.win();
            this.tournamentManager.putNextPlayersInArena();
            return;
        }


    }
}
