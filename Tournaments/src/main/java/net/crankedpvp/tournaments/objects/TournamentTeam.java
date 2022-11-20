package net.crankedpvp.tournaments.objects;

import lombok.Getter;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public class TournamentTeam {

    private TournamentPlayer tournamentTeamLeader;
    private List<TournamentPlayer> tournamentTeamMembers;
    @Getter
    private boolean isFighting;

    public TournamentTeam(TournamentPlayer tournamentTeamLeader, List<TournamentPlayer> tournamentTeamMembers) {
        this.tournamentTeamLeader = tournamentTeamLeader;
        this.tournamentTeamMembers = tournamentTeamMembers;
        this.isFighting = false;
    }

    public List<TournamentPlayer> getTournamentPlayersAsTournamentPlayers() {
        List<TournamentPlayer> players = this.tournamentTeamMembers.size() > 0 ? new ArrayList<>(this.tournamentTeamMembers) : new ArrayList<>();
        players.add(tournamentTeamLeader);
        return players;
    }

    public int getAmountOfPlayers() {
        return this.getTournamentPlayersAsTournamentPlayers().size();
    }

    public Player getTournamentTeamLeader() {
        return Bukkit.getPlayer(this.tournamentTeamLeader.getPlayerUUID());
    }

    public List<Player> getTournamentPlayersAsPlayers() {
        return getTournamentPlayersAsTournamentPlayers().stream().map(duelPlayer -> Bukkit.getPlayer(duelPlayer.getPlayerUUID())).collect(Collectors.toList());
    }

    public List<UUID> getTournamentPlayersAsPlayerUUIDs() {
        return getTournamentPlayersAsTournamentPlayers().stream().map(TournamentPlayer::getPlayerUUID).collect(Collectors.toList());
    }

    public int getRemainingPlayersAmount() {
        return (int) getTournamentPlayersAsTournamentPlayers().stream().filter(duelPlayer -> !duelPlayer.isDead()).count();
    }

    public TournamentPlayer getTournamentPlayerFromPlayer(Player player) {
        for(TournamentPlayer duelPlayer : getTournamentPlayersAsTournamentPlayers()) {
            if(duelPlayer.getPlayerUUID().equals(player.getUniqueId())) return duelPlayer;
        }
        return null;
    }
}
