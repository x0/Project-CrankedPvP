package net.crankedpvp.duels.struct;

import lombok.Getter;
import net.crankedpvp.duels.DuelsPlugin;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class DuelManager {

    private final DuelsPlugin plugin;
    public DuelManager(DuelsPlugin plugin) {
        this.plugin = plugin;
        this.duelMatches = new ArrayList<>();
    }

    public static String prefix = "&e&lDuels &8➥ ";

    @Getter
    private final List<DuelMatch> duelMatches;

    public List<DuelMatch> getActiveDuelMatches() {
        return duelMatches.stream().filter(duelMatch -> duelMatch.getDuelStatus().isActive()).collect(Collectors.toList());
    }

    public List<DuelMatch> getRequestedDuelMatches() {
        return duelMatches.stream().filter(duelMatch -> !duelMatch.getDuelStatus().isActive()).collect(Collectors.toList());
    }

    public DuelMatch getDuelMatchFromTeam(DuelTeam duelTeam) {
        for(DuelMatch duelMatch : this.duelMatches) {
            if(duelMatch.getTeamTwo().getDuelTeamLeader() == duelTeam.getDuelTeamLeader()) return duelMatch;
            if(duelMatch.getTeamOne().getDuelTeamLeader() == duelTeam.getDuelTeamLeader()) return duelMatch;
        }
        return null;
    }

    public boolean hasBeenDueled(DuelTeam duelTeam) {
        for(DuelMatch duelMatch : this.duelMatches) {
            if(duelMatch.getTeamTwo().getDuelTeamLeader() == duelTeam.getDuelTeamLeader()) return true;
            if(duelMatch.getTeamOne().getDuelTeamLeader() == duelTeam.getDuelTeamLeader()) return true;
        }
        return false;
    }
}
