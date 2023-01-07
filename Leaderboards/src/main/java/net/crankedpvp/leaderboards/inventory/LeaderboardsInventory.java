package net.crankedpvp.leaderboards.inventory;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.leaderboards.LeaderboardsAPI;
import net.crankedpvp.leaderboards.struct.Leaderboard;
import net.crankedpvp.leaderboards.struct.LeaderboardRegister;

import java.text.DecimalFormat;
import java.util.*;

public class LeaderboardsInventory {

    private static final DecimalFormat format = new DecimalFormat("#,###");
    private static final DecimalFormat decimalFormat = new DecimalFormat("#,###.#");

    private final Gui leaderboardInventory;

    public Gui getUI() {
        return this.leaderboardInventory;
    }

    Collection<Leaderboard> allLeaderboards = LeaderboardRegister.getInstance().getLeaderboards();

    public LeaderboardsInventory() {
        this.leaderboardInventory = new Gui(2, "Leaderboards");
        this.leaderboardInventory.setDefaultClickAction(event -> event.setCancelled(true));

        for(Leaderboard Leaderboard : this.allLeaderboards) {
            this.addLeaderboardItemToInventory(Leaderboard);
        }
    }

    private void addLeaderboardItemToInventory(Leaderboard leaderboard) {
        ItemBuilder itemBuilder = new ItemBuilder(leaderboard.getMaterial(), leaderboard.getSecondaryColor() + leaderboard.getName() + " Leaderboard");
        for(String string : LeaderboardsAPI.topPlayersInLeaderBoard(leaderboard)) {
            itemBuilder.addLoreLine(string);
        }
        this.leaderboardInventory.addItem(new GuiItem(itemBuilder.colorize().build()));
    }


}
