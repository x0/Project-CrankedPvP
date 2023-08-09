package net.crankedpvp.leaderboards.tasks;

import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.leaderboards.LeaderboardsAPI;
import org.bukkit.Bukkit;
import org.bukkit.scheduler.BukkitRunnable;

public class BroadcastRandomLeaderboardTask extends BukkitRunnable {

    @Override
    public void run() {
        for(String topThreeAsString : LeaderboardsAPI.getTopThreeAsStrings(LeaderboardsAPI.selectRandomLeaderboard())) {
            Bukkit.broadcastMessage(CC.translate(topThreeAsString));
        }
    }

}
