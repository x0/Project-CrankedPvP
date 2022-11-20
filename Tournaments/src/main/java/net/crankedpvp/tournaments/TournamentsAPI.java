package net.crankedpvp.tournaments;

import net.crankedpvp.teams.TeamsAPI;
import net.crankedpvp.teams.struct.Team;
import net.crankedpvp.tournaments.managers.TournamentManager;
import net.crankedpvp.tournaments.objects.TournamentPlayer;
import net.crankedpvp.tournaments.objects.TournamentTeam;
import org.bukkit.entity.Player;

import javax.annotation.Nullable;
import java.util.List;
import java.util.stream.Collectors;

public class TournamentsAPI {

    @Nullable
    public static TournamentTeam getTournamentTeamFromPlayer(Player player) {
        TournamentManager tournamentManager = CrankedTournaments.getInstance().getTournamentManager();
        for(TournamentTeam tournamentTeam : tournamentManager.getTeamParticipants()) {
            if(tournamentTeam.getTournamentPlayersAsPlayers().stream().anyMatch(tournamentPlayer -> tournamentPlayer.getUniqueId().equals(player.getUniqueId()))) {
                return tournamentTeam;
            }
        }
        return null;
    }

    public static TournamentTeam createTournamentTeam(Team team) {
        TournamentPlayer tournamentLeader = new TournamentPlayer(team.getLeader().getUniqueId());
        List<TournamentPlayer> tournamentPlayers = team.getMembers().stream().map(player -> new TournamentPlayer(player.getUniqueId())).collect(Collectors.toList());
        return new TournamentTeam(tournamentLeader, tournamentPlayers);
    }

    public static TournamentTeam createTournamentTeam(Player player) {
        return createTournamentTeam(TeamsAPI.getTeamFromPlayer(player));
    }


}
