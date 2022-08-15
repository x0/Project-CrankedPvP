package net.crankedpvp.gambling.crash.inventory;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.EconomyUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.gambling.GamblingPlugin;
import net.crankedpvp.gambling.crash.CrashAPI;
import net.crankedpvp.gambling.crash.manager.CrashManager;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.text.DecimalFormat;

public class CrashInventory {

    private static final DecimalFormat decimalFormat = new DecimalFormat("#.##");
    private static  final DecimalFormat moneyFormat = new DecimalFormat("#,###.00");

    private final GamblingPlugin plugin = GamblingPlugin.getInstance();
    private final CrashManager crashManager = GamblingPlugin.getInstance().getCrashManager();


    private final Gui crashInventory;

    public Gui getUI() {
        return this.crashInventory;
    }


    public CrashInventory(Player player) {
        crashManager.getPlayersWithCrashInventoryGUIOpen().add(player);
        this.crashInventory = new Gui(6, "Cranked Crash");
        this.crashInventory.setDefaultClickAction(event -> event.setCancelled(true));
        this.crashInventory.getFiller().fillBorder(new GuiItem(createFillerItem()));
        this.crashInventory.setCloseGuiAction(inventoryCloseEvent -> crashManager.getPlayersWithCrashInventoryGUIOpen().remove(player));
        ItemStack info = new ItemBuilder(Material.BOOK_AND_QUILL,
                "&cCrash Gambling",
                "&7Crash is a gambling game where",
                "&7a crash &cmultiplier &7quickly &fincreases",
                "&7starting at &c1.00x. &7The multiplier (if you cash",
                "&7out), determines how much &aprofit &7you make!",
                "",
                "&cBe careful, &7the game can &cend &7at any time,",
                "&7and if you haven't &fcashed out &7by then",
                "&7you get &cnothing.",
                "",
                "&fUse &c/crash <amount> &fto enter the game"
        ).colorize().build();

        ItemBuilder itemBuilder = new ItemBuilder(Material.REDSTONE,
                "&cLast 10 Crashes");
        itemBuilder.addLoreLine("&7The most recent crash is at the top");

        for (int crashNumber = this.crashManager.getRecentCrashes().size(); crashNumber > 1; crashNumber--) {
            double crash = this.crashManager.getRecentCrashes().get(crashNumber-1);
            String line = crash > 1.98 ? "&fCrash #" + (crashNumber-1) + ": &a" + decimalFormat.format(crash) + "x" : "&fCrash #" + (crashNumber-1) + ": &c" + decimalFormat.format(crash) + "x";
            itemBuilder.addLoreLine(line);
        }

        this.crashInventory.setItem(3, 9, new GuiItem(itemBuilder.colorize().build()));


        ItemStack stats = new ItemBuilder(Material.SIGN,
                "&cCrash Statistics",
                "&7Click to view stats").colorize().build();
        this.crashInventory.setItem(3, 1, new GuiItem(stats, event -> {
            player.closeInventory();
            crashManager.getPlayersWithCrashInventoryGUIOpen().remove(player);
            StatsInventory statsInventory = new StatsInventory(player, player);
            statsInventory.getUI().open(player);
        }));

        String lastBet = crashManager.getLastBets().containsKey(player) ? "&a$" + moneyFormat.format(crashManager.getLastBets().get(player)) : "&cNot Entered";
        ItemBuilder reenterBuilder = new ItemBuilder(Material.MINECART, "&c&lRe Enter Bet",
                "&fLast Bet: " + lastBet,
                "&fBalance: &a$" + moneyFormat.format(EconomyUtils.getBalance(player)));


        ItemBuilder autoCashOut = new ItemBuilder(Material.GOLD_INGOT, "&c&lAuto Cash Out",
                "&7The value set here will be the",
                "&7multiplier that is automatically cashed",
                "&7out at when you join the crash game",
                "",
                "&fAuto Payout: &c" + plugin.getGambleManager().getGambleUser(player.getUniqueId()).getCrashAutoPayout() + "x");

        this.crashInventory.updateItem(1, 5, new GuiItem(info));
        this.crashInventory.updateItem(6, 1, new GuiItem(autoCashOut.colorize().build()));
        this.crashInventory.updateItem(6, 9, new GuiItem(reenterBuilder.colorize().setGlowing().build(), event -> {
            if(crashManager.getLastBets().containsKey(player)) CrashAPI.tryBet(player, crashManager.getLastBets().get(player));
        }));

        updateCrashStar(this.crashManager.getCurrentCrashX());

        this.crashManager.getBets().forEach(this::updateInventoryWithNewPlayer);

    }

    private void updateInventoryWithNewPlayer(Player toUpdateWith, double bet) {
        ItemBuilder itemBuilder = new ItemBuilder(Material.SKULL_ITEM, 1, (short) 3,
                "&fPlayer: &a" + toUpdateWith.getName(),
                "&fBet: &a$" + moneyFormat.format(bet)).setSkullOwner(toUpdateWith.getName());
        this.crashInventory.addItem(new GuiItem(itemBuilder.colorize().build()));

    }

    public void updateCrashStar(double newCrashAmount) {
        if(!crashManager.isActive()) {

            String crashStarName = "&c&lCRASH @ " + decimalFormat.format(crashManager.getFinalCrashX()) + "x";

            ItemStack crashStar = new ItemBuilder(Material.BARRIER,
                    crashStarName,
                    "&7&oA new game will be starting soon...").colorize().build();

            this.crashInventory.updateItem(49, new GuiItem(crashStar));
            return;
        }

        String crashStarName = newCrashAmount < 1.98
                ? "&fCashout: &c" + decimalFormat.format(newCrashAmount) + "x"
                : "&fCashout: &a" + decimalFormat.format(newCrashAmount) + "x";


        ItemStack crashStar = new ItemBuilder(Material.NETHER_STAR,
                crashStarName).colorize().build();
        this.crashInventory.updateItem(49, new GuiItem(crashStar));
    }

    private ItemStack createFillerItem() {
        ItemStack item = new ItemStack(Material.STAINED_GLASS_PANE, 1, DyeColor.GRAY.getData());
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(CC.translate("&cCranked&fPvP"));
        item.setItemMeta(meta);
        return item;
    }


}
