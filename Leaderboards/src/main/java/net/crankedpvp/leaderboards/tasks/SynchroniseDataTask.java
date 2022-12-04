package net.crankedpvp.leaderboards.tasks;

import com.golfing8.kore.FactionsKore;
import com.golfing8.kore.feature.PlayerStatsFeature;
import net.crankedpvp.leaderboards.LeaderboardsPlugin;
import net.crankedpvp.leaderboards.inventory.LeaderboardsInventory;
import net.crankedpvp.leaderboards.struct.Leaderboard;
import net.crankedpvp.leaderboards.struct.LeaderboardRegister;
import net.crankedpvp.leaderboards.struct.PlayerStatsManager;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.scheduler.BukkitRunnable;

public class SynchroniseDataTask extends BukkitRunnable {

    private final FactionsKore factionsKore = FactionsKore.get();
    private final PlayerStatsManager playerStatsManager = LeaderboardsPlugin.getInstance().getPlayerStatsManager();

    @Override
    public void run() {
        Bukkit.getLogger().info("[Leaderboard] Started synchronising leaderboards stats & inventory");
        this.synchroniseKills();
        this.synchroniseDeaths();
        this.synchroniseKDR();
        LeaderboardsPlugin.getInstance().setLeaderboardsInventory(new LeaderboardsInventory());
        Bukkit.getLogger().info("[Leaderboard] Finished synchronising leaderboards stats & inventory");
    }

    private void synchroniseKills() {
        Leaderboard leaderboard = LeaderboardRegister.getInstance().getLeaderboardFromID("kills");
        leaderboard.getLeaderboardRankings().clear();

        PlayerStatsFeature playerStatsFeature = (PlayerStatsFeature) factionsKore.getFeature("stats");
        for(OfflinePlayer offlinePlayer : Bukkit.getOfflinePlayers()) {
            if(playerStatsFeature.getPlayerData(offlinePlayer.getUniqueId()).getKilled() <= 0) continue;
            leaderboard.getLeaderboardRankings().put(offlinePlayer.getUniqueId(), (double) playerStatsFeature.getPlayerData(offlinePlayer.getUniqueId()).getKilled());
        }
    }

    private void synchroniseDeaths() {
        Leaderboard leaderboard = LeaderboardRegister.getInstance().getLeaderboardFromID("deaths");
        leaderboard.getLeaderboardRankings().clear();
        PlayerStatsFeature playerStatsFeature = (PlayerStatsFeature) factionsKore.getFeature("stats");
        for(OfflinePlayer offlinePlayer : Bukkit.getOfflinePlayers()) {
            if(playerStatsFeature.getPlayerData(offlinePlayer.getUniqueId()).getDied() <= 0) continue;
            leaderboard.getLeaderboardRankings().put(offlinePlayer.getUniqueId(), (double) playerStatsFeature.getPlayerData(offlinePlayer.getUniqueId()).getDied());
        }
    }

    private void synchroniseKDR() {
        Leaderboard leaderboard = LeaderboardRegister.getInstance().getLeaderboardFromID("kdr");
        leaderboard.getLeaderboardRankings().clear();
        PlayerStatsFeature playerStatsFeature = (PlayerStatsFeature) factionsKore.getFeature("stats");
        for(OfflinePlayer offlinePlayer : Bukkit.getOfflinePlayers()) {
            if(playerStatsFeature.getPlayerData(offlinePlayer.getUniqueId()).getKilled() <= 0 || playerStatsFeature.getPlayerData(offlinePlayer.getUniqueId()).getDied() <= 0) continue;
            leaderboard.getLeaderboardRankings().put(offlinePlayer.getUniqueId(), (double) (playerStatsFeature.getPlayerData(offlinePlayer.getUniqueId()).getKilled() / playerStatsFeature.getPlayerData(offlinePlayer.getUniqueId()).getDied()));
        }
    }

}
