package net.crankedpvp.leaderboards.tasks;

import net.crankedpvp.leaderboards.LeaderboardsPlugin;
import net.crankedpvp.leaderboards.inventory.LeaderboardsInventory;
import org.bukkit.Bukkit;
import org.bukkit.scheduler.BukkitRunnable;

public class UpdateLeaderboardInventoryTask extends BukkitRunnable {

    @Override
    public void run() {
        Bukkit.getLogger().info("[Leaderboard] Started updating leaderboard inventory");
        LeaderboardsPlugin.getInstance().setLeaderboardsInventory(new LeaderboardsInventory());
        Bukkit.getLogger().info("[Leaderboard] Finished updating leaderboard inventory");
    }

}
