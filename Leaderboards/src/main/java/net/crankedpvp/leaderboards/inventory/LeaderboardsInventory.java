package net.crankedpvp.leaderboards.inventory;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import net.crankedpvp.crankedutils.utils.SortUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.leaderboards.LeaderboardsPlugin;
import net.crankedpvp.leaderboards.struct.Leaderboard;
import net.crankedpvp.leaderboards.struct.LeaderboardRegister;
import net.crankedpvp.leaderboards.struct.PlayerStats;
import net.crankedpvp.tournaments.CrankedTournaments;
import org.bukkit.Bukkit;

import java.text.DecimalFormat;
import java.util.*;

public class LeaderboardsInventory {

    private static final DecimalFormat format = new DecimalFormat("#,###");
    private static final DecimalFormat decimalFormat = new DecimalFormat("#,###.#");

    private final Gui leaderboardInventory;

    public Gui getUI() {
        return this.leaderboardInventory;
    }

    Collection<Leaderboard> Leaderboard = LeaderboardRegister.getInstance().getLeaderboards();

    public LeaderboardsInventory() {
        this.leaderboardInventory = new Gui(2, "Leaderboards");
        this.leaderboardInventory.setDefaultClickAction(event -> event.setCancelled(true));

        for(Leaderboard Leaderboard : this.Leaderboard) {
            this.addLeaderboardItemToInventory(Leaderboard);
        }
    }

    private void addLeaderboardItemToInventory(Leaderboard Leaderboard) {
        ItemBuilder itemBuilder = new ItemBuilder(Leaderboard.getMaterial(), Leaderboard.getSecondaryColor() + Leaderboard.getName() + " Leaderboard");
        itemBuilder.addLoreLine("&8&m------------------");
        Map<UUID, Double> map = SortUtils.sort(getUpdatedLeaderboardRankings(Leaderboard));
        int index = 1;
        for(Map.Entry<UUID, Double> playerDoubleEntry : map.entrySet()) {
            String value = playerDoubleEntry.getValue() % 1 == 0 ? format.format(playerDoubleEntry.getValue().intValue()) : decimalFormat.format(playerDoubleEntry.getValue());
            itemBuilder.addLoreLine("&7" + index + ". " + Leaderboard.getPrimaryColor() + Bukkit.getOfflinePlayer(playerDoubleEntry.getKey()).getName() +
                    " &7[" + Leaderboard.getSecondaryColor() + value + "&7]");
            if(index++==10) break;
        }
        itemBuilder.addLoreLine("&8&m------------------");

        this.leaderboardInventory.addItem(new GuiItem(itemBuilder.colorize().build()));
    }

    private Map<UUID, Double> getUpdatedLeaderboardRankings(Leaderboard Leaderboard) {
        Map<UUID, Double> map = new HashMap<>();
        for(PlayerStats playerStats : LeaderboardsPlugin.getInstance().getPlayerStatsManager().getCacheValues()) {
            switch(Leaderboard.getID().toLowerCase(Locale.ROOT)) {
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
                case "tournamentkills":
                    map.put(playerStats.getUuid(), (double) CrankedTournaments.getInstance().getTournamentManager().getFromCache(playerStats.getUuid().toString()).getKills());
                    break;
                case "tournamentwins":
                    map.put(playerStats.getUuid(), (double) CrankedTournaments.getInstance().getTournamentManager().getFromCache(playerStats.getUuid().toString()).getTournamenWins());
                    break;
            }
        }
        return map;
    }

}
