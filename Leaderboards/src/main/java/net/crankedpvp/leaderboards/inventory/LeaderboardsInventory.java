package net.crankedpvp.leaderboards.inventory;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import net.crankedpvp.crankedutils.utils.SortUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.leaderboards.struct.Leaderboard;
import net.crankedpvp.leaderboards.struct.LeaderboardRegister;
import org.bukkit.Bukkit;

import java.text.DecimalFormat;
import java.util.Collection;
import java.util.Map;
import java.util.UUID;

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
        itemBuilder.addLoreLine("&7━━━━━━━━━━━━━━━━━━━━");
        Map<UUID, Double> map = SortUtils.sort(leaderboard.getLeaderboardRankings());
        int index = 1;
        for(Map.Entry<UUID, Double> playerDoubleEntry : map.entrySet()) {
            String value = playerDoubleEntry.getValue() % 1 == 0 ? format.format(playerDoubleEntry.getValue().intValue()) : decimalFormat.format(playerDoubleEntry.getValue());
            itemBuilder.addLoreLine("&7" + index + ". " + leaderboard.getPrimaryColor() + Bukkit.getOfflinePlayer(playerDoubleEntry.getKey()).getName() +
                    " &7[" + leaderboard.getSecondaryColor() + value + "&7]");
            if(index++==10) break;
        }
        itemBuilder.addLoreLine("&7━━━━━━━━━━━━━━━━━━━━");

        this.leaderboardInventory.addItem(new GuiItem(itemBuilder.colorize().build()));
    }

}
