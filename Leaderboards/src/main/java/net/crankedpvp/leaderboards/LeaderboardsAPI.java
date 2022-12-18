package net.crankedpvp.leaderboards;

import net.crankedpvp.leaderboards.struct.PlayerStats;

import java.util.UUID;

public class LeaderboardsAPI {

    public static PlayerStats getPlayerStats(UUID uuid) {
        return LeaderboardsPlugin.getInstance().getPlayerStatsManager().getPlayerStats(uuid);
    }
}
