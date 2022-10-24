package net.crankedpvp.teams;

import net.crankedpvp.teams.struct.Team;
import net.crankedpvp.teams.struct.TeamManager;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;

public class TeamsAPI {

    private final static TeamManager teamManager = Teams.getInstance().getTeamManager();

    public static boolean isTeamLeader(Player player) {
        return teamManager.isTeamLeader(player);
    }

    public static List<Team> getTeams() {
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
        if(!team.getMembers().isEmpty()) players.addAll(team.getMembers());

        return players;
    }

    public static List<Player> getAllPlayersInTeam(Team team) {
        List<Player> players = new ArrayList<>();
        players.add(team.getLeader());
        players.addAll(team.getMembers());
        return players;
    }

    public static int getTeamSize(Player player) {
        return teamManager.getTeamFromPlayer(player).getMembers().size() + 1;
    }

    public static int getTeamSize(Team team) {
        return team.getMembers().size() + 1;
    }

    public static Team createTeam(Player player) {
        Team team = new Team(player, new ArrayList<>());
        teamManager.getTeams().add(team);
        return team;
    }

    public static void removePlayerFromTeam(Player player) {
        Team team = getTeamFromPlayer(player);
        List<Player> members = team.getMembers();
        members.remove(player);
        team.setMembers(members);
    }

    public static void deleteTeam(Player player) {
        teamManager.getTeams().remove(getTeamFromPlayer(player));
    }

    public static void deleteTeam(Team team) {
        teamManager.getTeams().remove(team);
    }
}
