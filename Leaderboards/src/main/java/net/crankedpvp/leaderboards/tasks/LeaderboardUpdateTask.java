package net.crankedpvp.leaderboards.tasks;

import net.crankedpvp.leaderboards.LeaderboardsAPI;
import net.crankedpvp.leaderboards.LeaderboardsPlugin;
import net.crankedpvp.leaderboards.inventory.LeaderboardsInventory;
import net.crankedpvp.leaderboards.struct.Leaderboard;
import org.bukkit.Bukkit;
import org.bukkit.scheduler.BukkitRunnable;

public class LeaderboardUpdateTask extends BukkitRunnable {

    @Override
    public void run() {
        for(Leaderboard leaderboard : LeaderboardsPlugin.getInstance().getLeaderboardRegister().getLeaderboards()) {
            LeaderboardsAPI.updateLeaderboard(leaderboard);
        }

        this.updateInventory();
    }

    private void updateInventory() {
        Bukkit.getLogger().info("[Leaderboard] Started updating leaderboard inventory");
        LeaderboardsPlugin.getInstance().setLeaderboardsInventory(new LeaderboardsInventory());
        Bukkit.getLogger().info("[Leaderboard] Finished updating leaderboard inventory");
    }

}
