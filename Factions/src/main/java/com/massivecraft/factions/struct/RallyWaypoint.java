package com.massivecraft.factions.struct;

import com.lunarclient.bukkitapi.object.LCWaypoint;
import org.bukkit.entity.Player;

import java.util.List;

public class RallyWaypoint {

    private final LCWaypoint lcWaypoint;
    private final List<Player> playersSentTo;

    public RallyWaypoint(LCWaypoint lcWaypoint, List<Player> playersSentTo) {
        this.lcWaypoint = lcWaypoint;
        this.playersSentTo = playersSentTo;
    }

    public List<Player> getPlayersSentTo() {
        return playersSentTo;
    }

    public LCWaypoint getLcWaypoint() {
        return lcWaypoint;
    }
}
