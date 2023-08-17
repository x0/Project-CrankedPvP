package net.crankedpvp.leaderboards;

import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.RandomUtils;
import net.crankedpvp.crankedutils.utils.SortUtils;
import net.crankedpvp.leaderboards.struct.Leaderboard;
import net.crankedpvp.leaderboards.struct.PlayerStats;
import net.crankedpvp.tournaments.CrankedTournaments;
import net.crankedpvp.tournaments.objects.TournamentPlayer;
import org.bukkit.Bukkit;

import java.text.DecimalFormat;
import java.util.*;

public class LeaderboardsAPI {

    public static Map<Leaderboard, List<String>> leaderboardListMap = new HashMap<>();

    private static final DecimalFormat format = new DecimalFormat("#,###");
    private static final DecimalFormat decimalFormat = new DecimalFormat("#,###.#");

    public static PlayerStats getPlayerStats(UUID uuid) {
        return LeaderboardsPlugin.getInstance().getPlayerStatsManager().getPlayerStats(uuid);
    }

    public static void updateLeaderboard(Leaderboard leaderboard) {
        List<String> list = new ArrayList<>();
        Map<UUID, Double> map = SortUtils.sort(getUpdatedLeaderboardRankings(leaderboard));
        int index = 1;
        list.add("&8&m------------------");
        for(Map.Entry<UUID, Double> playerDoubleEntry : map.entrySet()) {
            String value = playerDoubleEntry.getValue() % 1 == 0 ? format.format(playerDoubleEntry.getValue().intValue()) : decimalFormat.format(playerDoubleEntry.getValue());
            list.add("&7" + index + ". " + leaderboard.getPrimaryColor() + Bukkit.getOfflinePlayer(playerDoubleEntry.getKey()).getName() +
                    " &7[" + leaderboard.getSecondaryColor() + value + "&7]");
            if(index++==10) break;
        }
        list.add("&8&m------------------");
        leaderboardListMap.put(leaderboard, list);
    }

    public static List<String> getTopThreeAsStrings(Leaderboard leaderboard) {
        List<String> list = new ArrayList<>();
        Map<UUID, Double> map = SortUtils.sort(getUpdatedLeaderboardRankings(leaderboard));
        int index = 1;
        list.add(CC.translate(leaderboard.getSecondaryColor() + "Top 3 '" + leaderboard.getName() + "' Leaderboard"));
        //list.add("&8&m------------------");
        for(Map.Entry<UUID, Double> playerDoubleEntry : map.entrySet()) {
            String value = playerDoubleEntry.getValue() % 1 == 0 ? format.format(playerDoubleEntry.getValue().intValue()) : decimalFormat.format(playerDoubleEntry.getValue());
            list.add(" &7" + index + ". " + leaderboard.getPrimaryColor() + Bukkit.getOfflinePlayer(playerDoubleEntry.getKey()).getName() +
                    " &7[" + leaderboard.getSecondaryColor() + value + "&7]");
            if(index++==3) break;
        }
        //list.add("&8&m------------------");
        return list;
    }

    public static void updateLeaderboard(String leaderboard) {
        updateLeaderboard(LeaderboardsPlugin.getInstance().getLeaderboardRegister().getLeaderboardFromID(leaderboard));
    }

    public static Leaderboard selectRandomLeaderboard() {
        return RandomUtils.getRandomCollectionElement(LeaderboardsPlugin.getInstance().getLeaderboardRegister().getLeaderboards());
    }

    private static Map<UUID, Double> getUpdatedLeaderboardRankings(Leaderboard leaderboard) {
        Map<UUID, Double> map = new HashMap<>();

        for(PlayerStats playerStats : LeaderboardsPlugin.getInstance().getPlayerStatsManager().getCacheValues()) {
            TournamentPlayer tournamentPlayer = CrankedTournaments.getInstance().getTournamentManager().getFromCache(playerStats.getUuid().toString());
            switch(leaderboard.getID().toLowerCase(Locale.ROOT)) {
                case "kills":
                    map.put(playerStats.getUuid(), (double) playerStats.getKills());
                    break;
                case "deaths":
                    map.put(playerStats.getUuid(), (double) playerStats.getDeaths());
                    break;
                case "kdr":
                    map.put(playerStats.getUuid(), playerStats.getKDR());
                    break;
                case "petuses":
                    map.put(playerStats.getUuid(), (double) playerStats.getPetsUsed());
                    break;
                case "staritemsapplied":
                    map.put(playerStats.getUuid(), (double) playerStats.getStarItemsApplied());
                    break;
                case "bosskills":
                    map.put(playerStats.getUuid(), (double) playerStats.getBossKills());
                    break;
                case "mobkills":
                    map.put(playerStats.getUuid(), (double) playerStats.getMobKills());
                    break;
                case "expgained":
                    map.put(playerStats.getUuid(), (double) playerStats.getExpGained());
                    break;
                case "envoysopened":
                    map.put(playerStats.getUuid(), (double) playerStats.getEnvoysOpened());
                    break;
                case "averagexppermob":
                    map.put(playerStats.getUuid(), playerStats.getAverageXPPerMobKilled());
                    break;
                case "coresbroken":
                    map.put(playerStats.getUuid(), (double) playerStats.getCoresBroken());
                    break;
                case "shardsspent":
                    map.put(playerStats.getUuid(), playerStats.getShardsSpent());
                    break;
                case "underworldmobskilled":
                    map.put(playerStats.getUuid(), (double) playerStats.getUnderworldMobsKilled());
                    break;
                case "underworldessencegained":
                    map.put(playerStats.getUuid(), (double) playerStats.getUnderworldEssenceGained());
                    break;
                case "underworldskipsused":
                    map.put(playerStats.getUuid(), (double) playerStats.getUnderworldSkipsUsed());
                    break;
                case "tournamentkills":
                    double kills = tournamentPlayer == null ? 0 : tournamentPlayer.getKills();
                    map.put(playerStats.getUuid(), kills);
                    break;
                case "tournamentwins":
                    double wins = tournamentPlayer == null ? 0 : tournamentPlayer.getTournamenWins();
                    map.put(playerStats.getUuid(), wins);
                    break;
                case "cratekeysopened":
                    map.put(playerStats.getUuid(), (double) playerStats.getCrateKeysOpened());
                    break;
            }
        }
        return map;
    }
}
