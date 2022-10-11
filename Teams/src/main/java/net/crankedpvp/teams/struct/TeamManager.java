package net.crankedpvp.teams.struct;

import lombok.Getter;
import net.crankedpvp.teams.Teams;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TeamManager {

    private final Teams plugin;
    public TeamManager(Teams plugin) {
        this.plugin = plugin;
    }

    @Getter
    private final Map<Player, Team> teams = new HashMap<>();

    @Getter
    private final Map<Player, List<Team>> teamsInvitedTo = new HashMap<>();

    public Team getTeamFromPlayer(Player player) {
        for(Team team : this.teams.values()) {
            if(team.getLeader() == player) return team;
            if(team.getMembers().contains(player)) return team;
        }
        return new Team(player, new ArrayList<>());
    }

    public boolean hasTeam(Player player) {
        return getTeamFromPlayer(player) != null;
    }

    public boolean isTeamLeader(Player player) {
        return hasTeam(player) && getTeamFromPlayer(player).getLeader() == player;
    }

}
