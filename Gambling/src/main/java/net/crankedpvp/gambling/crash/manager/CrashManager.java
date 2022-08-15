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

    @Getter
    private final List<Player> playersWithCrashInventoryGUIOpen = new ArrayList<>();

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

    public void randomizeFinalCrashX() {
        if(Math.random() > 0.97) {
            this.setFinalCrashX(1.0D);
            return;
        }

        if(Math.random() > 0.9995) {
            this.setFinalCrashX(ThreadLocalRandom.current().nextInt(351, 1250) + Math.random());
            return;
        }

        if(ThreadLocalRandom.current().nextInt(100) > 75) {
            this.setFinalCrashX(1 + (Math.random() / 4));
            return;
        }

        if(ThreadLocalRandom.current().nextInt(100) > 70) {
            this.setFinalCrashX(1 + Math.random());
            return;
        }

        if(ThreadLocalRandom.current().nextInt(100) > 51) {
            this.setFinalCrashX(2 + Math.random());
            return;
        }

        if(ThreadLocalRandom.current().nextInt(100) > 30) {
            this.setFinalCrashX(3 + Math.random());
            return;
        }

        if(ThreadLocalRandom.current().nextInt(100) > 60) {
            this.setFinalCrashX(ThreadLocalRandom.current().nextInt(4, 6) + Math.random());
            return;
        }

        if(ThreadLocalRandom.current().nextInt(100) > 50) {
            this.setFinalCrashX(ThreadLocalRandom.current().nextInt(7, 16) + Math.random());
            return;
        }

        if(ThreadLocalRandom.current().nextInt(100) > 50) {
            this.setFinalCrashX(ThreadLocalRandom.current().nextInt(17, 100) + Math.random());
            return;
        }

        if(ThreadLocalRandom.current().nextInt(100) > 5) {
            this.setFinalCrashX(ThreadLocalRandom.current().nextInt(101, 350) + Math.random());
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
