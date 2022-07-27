package net.crankedpvp.teams;

import net.crankedpvp.teams.struct.Team;
import net.crankedpvp.teams.struct.TeamManager;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class TeamsAPI {

    private final static TeamManager teamManager = Teams.getInstance().getTeamManager();

    public static boolean isTeamLeader(Player player) {
        return teamManager.isTeamLeader(player);
    }

    public static Map<Player, Team> getTeams() {
        return teamManager.getTeams();
    }

    public static Team getTeamFromPlayer(Player player) {
        return teamManager.getTeamFromPlayer(player);
    }

    public static boolean hasTeam(Player player) {
        return teamManager.getTeamFromPlayer(player) != null;
    }

    public static Player getTeamLeader(Team team) {
        return team.getLeader();
    }

    public static Player getTeamLeader(Player player) {
        return teamManager.getTeamFromPlayer(player).getLeader();
    }

    public static List<Player> getAllPlayersInTeam(Player player) {
        List<Player> players = new ArrayList<>();
        Team team = teamManager.getTeamFromPlayer(player);
        players.add(team.getLeader());
        players.addAll(team.getMembers());

        return players;
    }

}
