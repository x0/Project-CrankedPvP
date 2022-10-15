package net.crankedpvp.teams.struct;

import lombok.Getter;
import net.crankedpvp.teams.Teams;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class TeamManager {

    private final Teams plugin;
    public TeamManager(Teams plugin) {
        this.plugin = plugin;
    }

    @Getter
    private final List<Team> teams = new ArrayList<>();

    @Getter
    private final Map<Player, List<Team>> teamsInvitedTo = new HashMap<>();

    public Team getOrCreateTeamFromPlayer(Player player) {
        for(Team team : this.teams) {
            if(team.getLeader().getUniqueId() == player.getUniqueId()) return team;
            if(team.getMembers().stream().map(player1 -> player.getUniqueId()).collect(Collectors.toList()).contains(player.getUniqueId())) return team;
        }
        return new Team(player, new ArrayList<>());
    }

    public Team getTeamFromPlayer(Player player) {
        for(Team team : this.teams) {
            if(team.getLeader().getUniqueId() == player.getUniqueId()) return team;
            if(team.getMembers().stream().map(Entity::getUniqueId).collect(Collectors.toList()).contains(player.getUniqueId())) return team;
        }
        return null;
    }

    public boolean hasTeam(Player player) {
        return getTeamFromPlayer(player) != null;
    }

    public boolean isTeamLeader(Player player) {
        return hasTeam(player) && getTeamFromPlayer(player).getLeader().getUniqueId() == player.getUniqueId();
    }

}
