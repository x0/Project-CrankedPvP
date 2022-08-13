package net.crankedpvp.gambling.crash.manager;

import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.crankedutils.utils.Pair;
import net.crankedpvp.crankedutils.utils.Queue;
import net.crankedpvp.gambling.GamblingPlugin;
import net.crankedpvp.gambling.crash.struct.CrashGame;
import net.crankedpvp.gambling.crash.struct.CrashGraph;
import net.crankedpvp.gambling.data.GambleUser;
import org.bukkit.entity.Player;

import java.util.*;

public class CrashManager {

    private final GamblingPlugin plugin;
    public CrashManager(GamblingPlugin plugin) {
        this.plugin = plugin;
    }

    @Getter
    private final Map<Player, CrashGraph> playerCrashGraphMap = new HashMap<>();
    //TODO change to uuid

    @Getter @Setter
    private boolean active;

    @Getter @Setter
    private double currentCrashX;

    @Getter @Setter
    private double finalCrashX;

    @Getter
    private final List<Player> playersWithCrashInventoryGUIOpen = new ArrayList<>();

    @Getter
    private final Map<Player, Double> bets = new HashMap<>();

    @Getter
    private final Map<Player, Pair<Double, Double>> cashedAt = new HashMap<>();

    @Getter
    private final LinkedList<Double> recentCrashes = new LinkedList<>();

    public void randomizeFinalCrashX() {
        this.setFinalCrashX(5D);
    }

    public boolean hasBetted(Player player) {
        return bets.containsKey(player);
    }

    public void save() {
        for (Map.Entry<Player, CrashGraph> entry : playerCrashGraphMap.entrySet()) {
            Player player = entry.getKey();
            CrashGraph graph = entry.getValue();
            plugin.getGambleManager().getGambleUser(player.getUniqueId()).setCrashGraph(graph);
        }
    }

    public void load() {
        for (GambleUser gambleUser : plugin.getGambleManager().getCacheValues()) {
            playerCrashGraphMap.put(gambleUser.getUuid(), gambleUser.getCrashGraph());
        }
    }



}
