package net.crankedpvp.gambling.roulette.inventory;

import dev.triumphteam.gui.components.GuiType;
import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.gambling.GamblingPlugin;
import net.crankedpvp.gambling.data.GambleUser;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

public class RouletteInformationInventory {


    private static final DecimalFormat decimalFormat = new DecimalFormat("#.##");
    private static  final DecimalFormat moneyFormat = new DecimalFormat("#,###.00");


    private final Gui rouletteInformationInventory;

    public Gui getUI() {
        return this.rouletteInformationInventory;
    }


    public RouletteInformationInventory(Player player) {
        this.rouletteInformationInventory = new Gui(GuiType.HOPPER, "Cranked Roulette");
        this.rouletteInformationInventory.setDefaultClickAction(event -> event.setCancelled(true));

        ItemStack info = new ItemBuilder(Material.BOOK_AND_QUILL,
                "&cRoulette Gambling",
                "&fUse &c/roulette <amount> &fto enter the game"
        ).colorize().build();

        GambleUser gambleUser = GamblingPlugin.getInstance().getGambleManager().getGambleUser(player.getUniqueId());
        List<String> playerStatsLore = new ArrayList<>();
        playerStatsLore.add("&fWins: &a" + gambleUser.getMinesWins());
        playerStatsLore.add("&fWinnings: &a$" + moneyFormat.format(gambleUser.getMinesWinnings()));
        playerStatsLore.add("&fLosses: &c" + gambleUser.getMinesLosses());
        playerStatsLore.add("&fLosings: &c$" + moneyFormat.format(gambleUser.getMinesLosings()));
        playerStatsLore.add("&fRatio: &7[" + gambleUser.getMinesWinLossRatio(":") + "]");
        ItemBuilder playerStatsItemBuilder = new ItemBuilder(Material.PAPER,
                "&cMines Stats",
                playerStatsLore);

        this.rouletteInformationInventory.setItem(3, new GuiItem(playerStatsItemBuilder.setGlowing().colorize().build()));
        this.rouletteInformationInventory.setItem(2, new GuiItem(info));

        this.rouletteInformationInventory.setItem(4, new GuiItem(createExitItem(), event -> player.closeInventory()));
        this.rouletteInformationInventory.setItem(0, new GuiItem(createExitItem(), event -> player.closeInventory()));
    }

    private ItemStack createExitItem() {
        return new ItemBuilder(Material.FENCE_GATE, "&cExit mines menu").colorize().build();
    }


}
