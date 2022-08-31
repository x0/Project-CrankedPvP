package net.crankedpvp.gambling.crash.manager;

import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.crankedutils.utils.Pair;
import net.crankedpvp.gambling.GamblingPlugin;
import net.crankedpvp.gambling.crash.struct.CrashGraph;
import org.bukkit.entity.Player;

import java.util.*;
import java.util.concurrent.ThreadLocalRandom;

public class CrashManager {

    private final GamblingPlugin plugin;
    public CrashManager(GamblingPlugin plugin) {
        this.plugin = plugin;
    }

    @Getter
    private final Map<UUID, CrashGraph> playerCrashGraphMap = new HashMap<>();

    @Getter @Setter
    private boolean active;

    @Getter @Setter
    private double currentCrashX;

    @Getter @Setter
    private double finalCrashX;

    @Getter @Setter
    private List<Player> playersWithCrashInventoryGUIOpen = new ArrayList<>();

    @Getter
    private final Map<Player, Double> bets = new HashMap<>();

    @Getter
    private final Map<Player, Double> waitingToJoinCrash = new HashMap<>();

    @Getter
    private final Map<Player, Pair<Double, Double>> cashedAt = new HashMap<>();

    @Getter
    private final LinkedList<Double> recentCrashes = new LinkedList<>();

    @Getter
    private final Map<Player, Double> lastBets = new HashMap<>();

    @Getter
    private final Map<Integer, Integer> lastBigCrashes = new HashMap<>();


    public void setupLastBigCrashes() {
        this.lastBigCrashes.put(1000, 0);
        this.lastBigCrashes.put(500, 0);
        this.lastBigCrashes.put(250, 0);
        this.lastBigCrashes.put(100, 0);
        this.lastBigCrashes.put(50, 0);
        this.lastBigCrashes.put(25, 0);
        this.lastBigCrashes.put(10, 0);
        this.lastBigCrashes.put(5, 0);
    }

    public void randomizeFinalCrashX() {
        if(Math.random() > 0.97) {
            this.setFinalCrashX(1.0D);
            return;
        }

        if(Math.random() > 0.9995) {
            this.setFinalCrashX(ThreadLocalRandom.current().nextInt(351, 1250) + Math.random());
            return;
        }

        if(ThreadLocalRandom.current().nextInt(100) > 85) {
            this.setFinalCrashX(1 + (Math.random() / 3));
            return;
        }

        if(ThreadLocalRandom.current().nextInt(100) > 60) {
            this.setFinalCrashX(1 + Math.random());
            return;
        }

        if(ThreadLocalRandom.current().nextInt(100) > 51) {
            this.setFinalCrashX(2 + Math.random());
            return;
        }

        if(ThreadLocalRandom.current().nextInt(100) > 50) {
            this.setFinalCrashX(3 + Math.random());
            return;
        }

        if(ThreadLocalRandom.current().nextInt(100) > 50) {
            this.setFinalCrashX(ThreadLocalRandom.current().nextDouble(4, 16));
            return;
        }

        if(ThreadLocalRandom.current().nextInt(100) > 50) {
            this.setFinalCrashX(ThreadLocalRandom.current().nextDouble(17, 100));
            return;
        }

        if(ThreadLocalRandom.current().nextInt(100) > 10) {
            this.setFinalCrashX(ThreadLocalRandom.current().nextDouble(101, 350) + Math.random());
            return;
        }

        this.setFinalCrashX(ThreadLocalRandom.current().nextInt(351, 1250) + Math.random());
    }

    public boolean hasBetted(Player player) {
        return bets.containsKey(player);
    }


    /*
    public void save() {
        for (Map.Entry<UUID, CrashGraph> entry : playerCrashGraphMap.entrySet()) {
            UUID uuid = entry.getKey();
            CrashGraph graph = entry.getValue();
            plugin.getGambleManager().getGambleUser(uuid).setCrashGraph(graph);
        }
    }

    public void load() {
        for (GambleUser gambleUser : plugin.getGambleManager().getCacheValues()) {
            playerCrashGraphMap.put(gambleUser.getUuid(), gambleUser.getCrashGraph());
        }
    }
     */



}
