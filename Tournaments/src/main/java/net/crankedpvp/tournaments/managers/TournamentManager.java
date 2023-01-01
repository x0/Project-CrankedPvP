package net.crankedpvp.tournaments.managers;

import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.crankedutils.utils.Queue;
import net.crankedpvp.tournaments.TournamentsPlugin;
import net.crankedpvp.tournaments.TournamentsAPI;
import net.crankedpvp.tournaments.constants.TournamentStatus;
import net.crankedpvp.tournaments.struct.TournamentArena;
import net.crankedpvp.tournaments.struct.TournamentMatch;
import net.crankedpvp.tournaments.struct.TournamentPlayer;
import net.crankedpvp.tournaments.struct.TournamentTeam;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.event.player.PlayerTeleportEvent;

import java.util.ArrayList;
import java.util.List;

public class TournamentManager {

    private TournamentsPlugin plugin;
    public TournamentManager(TournamentsPlugin plugin) {
        this.plugin = plugin;
        this.tournamentParticipants = new ArrayList<>();
        this.teamQueue = new Queue<>();
    }

    @Getter @Setter
    private TournamentStatus status;

    @Getter @Setter
    private int teamSize;

    @Getter
    private Queue<TournamentTeam> teamQueue;

    @Getter
    private List<TournamentTeam> tournamentParticipants;

    @Getter
    private final List<TournamentMatch> tournamentMatchList = new ArrayList<>();

    public boolean isActive() {
        return this.status == TournamentStatus.ACTIVE;
    }

    public boolean isJoinable() {
        return this.status == TournamentStatus.JOINABLE;
    }

    public boolean isInactive() {
        return this.status == TournamentStatus.INACTIVE;
    }

    public void putNextPlayersInArena() {
        if(this.teamQueue.size() == 1) {
            this.selectWinner(this.teamQueue.dequeue());
            return;
        }

        System.out.println("here");

        if(this.teamQueue.size() < 2) return;
        System.out.println("here2");
        for(TournamentArena tournamentArena : this.plugin.getArenaManager().getCacheValues()) {
            System.out.println("arena name: " + tournamentArena.getArenaName());
            if(tournamentArena.isActive()) continue;
            this.setupTournamentMatch(tournamentArena);
        }
    }

    private void setupTournamentMatch(TournamentArena tournamentArena) {
        tournamentArena.setActive(true);
        TournamentMatch tournamentMatch = new TournamentMatch(this.teamQueue.dequeue(), this.teamQueue.dequeue(), tournamentArena);
        tournamentMatch.start();
        this.tournamentMatchList.add(tournamentMatch);
    }

    private void selectWinner(TournamentTeam winningTeam) {
        Bukkit.broadcastMessage(winningTeam.getLeader().getPlayer().getName() + " wins");
        winningTeam.teleport(Bukkit.getWorld("world").getSpawnLocation());
        winningTeam.clearInventory();
    }

    public String getTournamentTeamSizeFixedString() {
        return this.teamSize + "v" + this.teamSize;
    }

    public void end() {
        this.teleportAllPlayersToSpawn();
        this.teamQueue.clear();
        this.setStatus(TournamentStatus.INACTIVE);
        this.tournamentMatchList.clear();
        for(TournamentArena tournamentArena : this.plugin.getArenaManager().getCacheValues()) {
            tournamentArena.setActive(false);
        }
    }

    private void teleportAllPlayersToSpawn() {
        while(this.teamQueue.hasItems()) {
            TournamentTeam tournamentTeam = this.teamQueue.dequeue();
            for(TournamentPlayer tournamentPlayer : tournamentTeam.getAllPlayers()) {
                tournamentPlayer.getPlayer().teleport(Bukkit.getWorld("world").getSpawnLocation(), PlayerTeleportEvent.TeleportCause.UNKNOWN);
                TournamentsAPI.clearInventory(tournamentPlayer.getPlayer());
            }
        }
    }

    public void setupQueue() {
        for(TournamentTeam tournamentTeam : this.getTournamentParticipants()) {
            this.teamQueue.enqueue(tournamentTeam);
        }
    }


    public Location getWaitingRoomLocation() {
        return new Location(Bukkit.getWorld("world"), 50, 50, 50);
    }
}
