package net.crankedpvp.leaderboards.inventory;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import net.crankedpvp.crankedutils.utils.SortUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.leaderboards.LeaderboardsPlugin;
import net.crankedpvp.leaderboards.struct.Leaderboard;
import net.crankedpvp.leaderboards.struct.LeaderboardRegister;
import net.crankedpvp.leaderboards.struct.PlayerStats;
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

    Collection<Leaderboard> leaderboards = LeaderboardRegister.getInstance().getLeaderboards();

    public LeaderboardsInventory() {
        this.leaderboardInventory = new Gui(2, "Leaderboards");
        this.leaderboardInventory.setDefaultClickAction(event -> event.setCancelled(true));

        for(Leaderboard leaderboard : this.leaderboards) {
            this.addLeaderboardItemToInventory(leaderboard);
        }
    }

    private void addLeaderboardItemToInventory(Leaderboard leaderboard) {
        ItemBuilder itemBuilder = new ItemBuilder(leaderboard.getMaterial(), leaderboard.getSecondaryColor() + leaderboard.getName() + " Leaderboard");
        itemBuilder.addLoreLine("&8&m━━━━━━━━━━━━━━━━━━━━");
        Map<UUID, Double> map = SortUtils.sort(getUpdatedLeaderboardRankings(leaderboard));
        int index = 1;
        for(Map.Entry<UUID, Double> playerDoubleEntry : map.entrySet()) {
            String value = playerDoubleEntry.getValue() % 1 == 0 ? format.format(playerDoubleEntry.getValue().intValue()) : decimalFormat.format(playerDoubleEntry.getValue());
            itemBuilder.addLoreLine("&7" + index + ". " + leaderboard.getPrimaryColor() + Bukkit.getOfflinePlayer(playerDoubleEntry.getKey()).getName() +
                    " &7[" + leaderboard.getSecondaryColor() + value + "&7]");
            if(index++==10) break;
        }
        itemBuilder.addLoreLine("&8&m━━━━━━━━━━━━━━━━━━━━");

        this.leaderboardInventory.addItem(new GuiItem(itemBuilder.colorize().build()));
    }

    private Map<UUID, Double> getUpdatedLeaderboardRankings(Leaderboard leaderboard) {
        Map<UUID, Double> map = new HashMap<>();
        for(PlayerStats playerStats : LeaderboardsPlugin.getInstance().getPlayerStatsManager().getCacheValues()) {
            if(leaderboard.getID().toLowerCase(Locale.ROOT).equals("kills")) map.put(playerStats.getUuid(), (double) playerStats.getKills());
            if(leaderboard.getID().toLowerCase(Locale.ROOT).equals("deaths")) map.put(playerStats.getUuid(), (double) playerStats.getDeaths());
            if(leaderboard.getID().toLowerCase(Locale.ROOT).equals("kdr")) map.put(playerStats.getUuid(), playerStats.getKDR());
            if(leaderboard.getID().toLowerCase(Locale.ROOT).equals("petuses")) map.put(playerStats.getUuid(), (double) playerStats.getPetsUsed());
            if(leaderboard.getID().toLowerCase(Locale.ROOT).equals("staritemsapplied")) map.put(playerStats.getUuid(), (double) playerStats.getStarItemsApplied());
            if(leaderboard.getID().toLowerCase(Locale.ROOT).equals("bosskills")) map.put(playerStats.getUuid(), (double) playerStats.getBossKills());
            if(leaderboard.getID().toLowerCase(Locale.ROOT).equals("mobkills")) map.put(playerStats.getUuid(), (double) playerStats.getMobKills());
            if(leaderboard.getID().toLowerCase(Locale.ROOT).equals("expgained")) map.put(playerStats.getUuid(), (double) playerStats.getExpGained());
            if(leaderboard.getID().toLowerCase(Locale.ROOT).equals("envoysopened")) map.put(playerStats.getUuid(), (double) playerStats.getEnvoysOpened());
            if(leaderboard.getID().toLowerCase(Locale.ROOT).equals("averagexppermob")) map.put(playerStats.getUuid(), playerStats.getAverageXPPerMobKilled());
        }
        return map;
    }

}
