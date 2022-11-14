package net.crankedpvp.tournaments.objects;

import lombok.AllArgsConstructor;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@AllArgsConstructor
public class TournamentTeam {

    private TournamentPlayer tournamentTeamLeader;
    private List<TournamentPlayer> tournamentTeamMembers;

    public List<TournamentPlayer> getDuelPlayersAsDuelPlayers() {
        List<TournamentPlayer> players = this.tournamentTeamMembers.size() > 0 ? new ArrayList<>(this.tournamentTeamMembers) : new ArrayList<>();
        players.add(tournamentTeamLeader);
        return players;
    }

    public int getAmountOfPlayers() {
        return this.getDuelPlayersAsDuelPlayers().size();
    }

    public Player getTournamentTeamLeader() {
        return Bukkit.getPlayer(this.tournamentTeamLeader.getPlayerUUID());
    }

    public List<Player> getTournamentPlayersAsPlayers() {
        return getDuelPlayersAsDuelPlayers().stream().map(duelPlayer -> Bukkit.getPlayer(duelPlayer.getPlayerUUID())).collect(Collectors.toList());
    }

    public List<UUID> getTournamentPlayersAsPlayerUUIDs() {
        return getDuelPlayersAsDuelPlayers().stream().map(TournamentPlayer::getPlayerUUID).collect(Collectors.toList());
    }

    public int getRemainingPlayersAmount() {
        return (int) getDuelPlayersAsDuelPlayers().stream().filter(duelPlayer -> !duelPlayer.isDead()).count();
    }

    public TournamentPlayer getTournamentPlayerFromPlayer(Player player) {
        for(TournamentPlayer duelPlayer : getDuelPlayersAsDuelPlayers()) {
            if(duelPlayer.getPlayerUUID().equals(player.getUniqueId())) return duelPlayer;
        }
        return null;
    }
}
