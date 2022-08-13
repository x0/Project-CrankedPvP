package net.crankedpvp.gambling.crash.manager;

import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.crankedutils.utils.Pair;
import net.crankedpvp.gambling.GamblingPlugin;
import net.crankedpvp.gambling.crash.struct.CrashGame;
import net.crankedpvp.gambling.crash.struct.CrashGraph;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CrashManager {

    private final GamblingPlugin plugin;
    public CrashManager(GamblingPlugin plugin) {
        this.plugin = plugin;
    }

    @Getter
    private final Map<Player, CrashGraph> playerCrashGraphMap = new HashMap<>();

    @Getter @Setter
    private boolean active;

    @Getter @Setter
    private double currentCrashX;

    @Getter @Setter
    private double finalCrashX;

    @Getter
    private final List<Player> playersWithCrashInventoryGUIOpen = new ArrayList<>();

    @Getter
    private Map<Player, Double> bets = new HashMap<>();

    @Getter
    private Map<Player, Pair<Double, Double>> cashedAt = new HashMap<>();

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


}
