package net.crankedpvp.gambling.crash.inventory;

import de.tr7zw.nbtapi.NBTItem;
import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import dev.triumphteam.gui.guis.PaginatedGui;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.NumberUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.gambling.GamblingPlugin;
import net.crankedpvp.gambling.crash.CrashAPI;
import net.crankedpvp.gambling.crash.manager.CrashManager;
import net.crankedpvp.gambling.crash.struct.CrashGraph;
import net.crankedpvp.gambling.crash.struct.CrashPlayer;
import org.bukkit.Bukkit;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

public class StatsInventory {

    private static final DecimalFormat decimalFormat = new DecimalFormat("#.##");
    private static  final DecimalFormat moneyFormat = new DecimalFormat("#,###.00");

    private final CrashManager crashManager = GamblingPlugin.getInstance().getCrashManager();


    private final PaginatedGui statsMenu;

    public PaginatedGui getUI() {
        return this.statsMenu;
    }


    public StatsInventory(Player player, OfflinePlayer statsOf) {
        this.statsMenu = new PaginatedGui(6, 28, "Crash Stats");
        this.statsMenu.setDefaultClickAction(event -> event.setCancelled(true));
        this.statsMenu.getFiller().fillBorder(new GuiItem(createFillerItem()));

        List<String> statsLore = new ArrayList<>();
        CrashGraph crashGraph = GamblingPlugin.getInstance().getCrashManager().getPlayerCrashGraphMap().get(statsOf.getUniqueId());
        statsLore.add("&fOverall Wins: &a" + CrashAPI.getCrashWins(crashGraph));
        statsLore.add("&fOverall Losses: &c" + CrashAPI.getCrashLosses(crashGraph));
        statsLore.add("&fMoney Won: &a$" + NumberUtils.coolFormat(CrashAPI.getCrashWinnings(crashGraph)));
        statsLore.add("&fMoney Lost: &c$" + NumberUtils.coolFormat( CrashAPI.getCrashLosings(crashGraph)));
        double profit = CrashAPI.getCrashNetProfit(crashGraph);
        String netProfit = profit >= 0 ? "&fNet Profit: &a$" + NumberUtils.coolFormat(profit) :  "&fNet Profit: &c$" +  NumberUtils.coolFormat(profit);
        statsLore.add(netProfit);
        ItemStack info = new ItemBuilder(Material.BOOK_AND_QUILL, "&cCrash Stats")
                .setLore(statsLore).colorize().build();

        ItemStack prevPage = new ItemBuilder(Material.ARROW, "&c<- Previous Page", "&7Right-Click&7 to go to the previous page.").colorize().build();
        ItemStack nextPage = new ItemBuilder(Material.ARROW, "&aNext Page ->", "&7Right-Click&7 to go to the next page.").colorize().build();

        this.statsMenu.setItem(6, 1, new GuiItem(prevPage, event -> {
            this.statsMenu.previous();
            event.setCancelled(true);
        }));
        this.statsMenu.setItem(6, 9, new GuiItem(nextPage, event -> {
            this.statsMenu.next();
            event.setCancelled(true);
        }));

        this.statsMenu.setItem(6, 5, new GuiItem(createExitItem(), event -> {
            player.closeInventory();
            CrashInventory menu = new CrashInventory(player);
            menu.getUI().open(player);
        }));

        this.statsMenu.setItem(4, new GuiItem(info));
        crashManager.getPlayerCrashGraphMap().get(statsOf.getUniqueId()).getCrashGames().forEach(crashGame -> {
            ItemStack itemStack;
            List<String> lore = new ArrayList<>();
            CrashPlayer crashPlayer = CrashAPI.getPlayerFromCrashGame(statsOf, crashGame);
            String line = crashGame.getCrashX() >= 1.98D ? "&fCrashed: &a" + decimalFormat.format(crashGame.getCrashX()) + "x" : "&fCrashed: &c" + decimalFormat.format(crashGame.getCrashX()) + "x";
            lore.add(line);
            if(CrashAPI.didPlayerWin(statsOf, crashGame)) {
                ItemBuilder itemBuilder = new ItemBuilder(Material.SUGAR, "&aCrash Win");
                lore.add("&fCashout: &a" + decimalFormat.format(crashPlayer.getCashout()) + "x");
                lore.add("&fBet: &a$" + moneyFormat.format(crashPlayer.getMoney()));
                lore.add("&fProfit: &a$" + moneyFormat.format((crashPlayer.getCashout() * crashPlayer.getMoney()) - crashPlayer.getMoney()));
                itemBuilder.setLore(lore);
                itemStack = itemBuilder.colorize().build();
            } else {
                ItemBuilder itemBuilder = new ItemBuilder(Material.REDSTONE, "&cCrash Lose");
                lore.add("&fCashout: &cBUST");
                lore.add("&fBet: &a$" + moneyFormat.format(crashPlayer.getMoney()));
                lore.add("&fProfit: &c$0.0");
                itemBuilder.setLore(lore);
                itemStack = itemBuilder.colorize().build();
            }

            NBTItem nbtItem = new NBTItem(itemStack);
            nbtItem.setString("crashGameID", String.valueOf(crashGame.getCrashGameID()));
            this.statsMenu.addItem(new GuiItem(nbtItem.getItem(), event -> {
                CrashGameInventory crashGameInventory = new CrashGameInventory(player, crashGame);
                crashGameInventory.getUI().open(player);
            }));

        });

    }

    private ItemStack createExitItem() {
        return new ItemBuilder(Material.FENCE_GATE, "&cGo back to Crash Menu").colorize().build();
    }

    private ItemStack createFillerItem() {
        ItemStack item = new ItemStack(Material.STAINED_GLASS_PANE, 1, DyeColor.GRAY.getData());
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(CC.translate("&cCranked&fPvP"));
        item.setItemMeta(meta);
        return item;
    }
}
