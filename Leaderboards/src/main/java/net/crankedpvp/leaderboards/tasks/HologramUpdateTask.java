package net.crankedpvp.leaderboards.tasks;

import com.gmail.filoghost.holographicdisplays.api.Hologram;
import com.gmail.filoghost.holographicdisplays.api.line.TextLine;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.leaderboards.LeaderboardsAPI;
import net.crankedpvp.leaderboards.LeaderboardsPlugin;
import net.crankedpvp.leaderboards.struct.Leaderboard;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.List;

public class HologramUpdateTask extends BukkitRunnable {

    private final LeaderboardsPlugin plugin = LeaderboardsPlugin.getInstance();
    private final Hologram hologram = plugin.getHologram();

    @Override
    public void run() {
        Leaderboard leaderboard = LeaderboardsAPI.selectRandomLeaderboard();
        ((TextLine)hologram.getLine(0)).setText(CC.translate(leaderboard.getSecondaryColor() + "&l" + leaderboard.getName() + " Leaderboard"));
        List<String> stringList = LeaderboardsAPI.leaderboardListMap.get(leaderboard);
        //LeaderboardsAPI.updateLeaderboard(leaderboard);
        for (int i = 1; i < stringList.size(); i++) {
            ((TextLine)hologram.getLine(i)).setText(CC.translate(stringList.get(i-1)));
        }

    }
}
