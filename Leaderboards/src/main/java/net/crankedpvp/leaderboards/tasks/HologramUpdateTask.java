package net.crankedpvp.leaderboards.tasks;

import com.gmail.filoghost.holographicdisplays.api.Hologram;
import com.gmail.filoghost.holographicdisplays.api.HologramsAPI;
import com.gmail.filoghost.holographicdisplays.api.line.TextLine;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.leaderboards.LeaderboardsAPI;
import net.crankedpvp.leaderboards.LeaderboardsPlugin;
import net.crankedpvp.leaderboards.struct.Leaderboard;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.List;

public class HologramUpdateTask extends BukkitRunnable {
    private LeaderboardsPlugin plugin = LeaderboardsPlugin.getInstance();
    private Hologram hologram = plugin.getHologram();
    @Override
    public void run() {
        Leaderboard leaderboard = LeaderboardsAPI.selectRandomLeaderboard();
        ((TextLine)hologram.getLine(0)).setText(CC.translate(leaderboard.getPrimaryColor() + "&l" + leaderboard.getName() + " Leaderboard"));
        List<String> stringList = LeaderboardsAPI.topPlayersInLeaderBoard(leaderboard);
        for (int i = 1; i < stringList.size()+1; i++) {
            ((TextLine)hologram.getLine(i)).setText(CC.translate(stringList.get(i-1)));
        }

    }
}
