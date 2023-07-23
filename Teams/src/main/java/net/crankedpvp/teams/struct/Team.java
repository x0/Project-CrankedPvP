package net.crankedpvp.teams.struct;

import org.bukkit.entity.Player;
import java.util.List;
import java.util.function.Predicate;

public class Team {

    private Player leader;
    private List<Player> members;

    public Team(Player leader, List<Player> members) {
        this.leader = leader;
        this.members = members;
    }
    public Player getLeader() {
        return leader;
    }

    public List<Player> getMembers() {
        return members;
    }

    public void setLeader(Player leader) {
        this.leader = leader;
    }

    public void setMembers(List<Player> members) {
        this.members = members;
    }

}
