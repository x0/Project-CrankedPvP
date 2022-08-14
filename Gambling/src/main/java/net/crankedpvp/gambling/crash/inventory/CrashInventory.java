package net.crankedpvp.gambling.crash.inventory;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.gambling.GamblingPlugin;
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
                "&fUse &c/crash bet <amount> &fto enter the game"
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


        if(crashManager.getPlayerCrashGraphMap().containsKey(player.getUniqueId()) && !crashManager.getPlayerCrashGraphMap().get(player.getUniqueId()).getCrashGames().isEmpty()) {

            ItemStack stats = new ItemBuilder(Material.SIGN,
                    "&cCrash Statistics",
                    "&7Click to view stats").colorize().build();
            this.crashInventory.setItem(3, 1, new GuiItem(stats, event -> {
                player.closeInventory();
                crashManager.getPlayersWithCrashInventoryGUIOpen().remove(player);
                StatsInventory statsInventory = new StatsInventory(player, player);
                statsInventory.getUI().open(player);
            }));

            /*

            List<String> loreLines = new ArrayList<>();
            crashManager.getPlayerCrashGraphMap().get(player.getUniqueId()).getCrashGames().forEach(crashGame -> {
                if(CrashAPI.didPlayerWin(player, crashGame)) {
                    CrashPlayer crashPlayer = CrashAPI.getPlayerFromCrashGame(player, crashGame);
                    double winnings = crashPlayer.getMoney() * crashPlayer.getCashout();
                    double getPlayerCrashX = crashPlayer.getCashout();
                    loreLines.add("&aCrashed: &f" + decimalFormat.format(crashGame.getCrashX()) + "x &7[Cashout: " + getPlayerCrashX + "x] &8- &f$" + moneyFormat.format(crashPlayer.getMoney()) + " &7-> &a$"+ moneyFormat.format(winnings));
                } else {
                    loreLines.add("&cCrashed: &f" + decimalFormat.format(crashGame.getCrashX()) + "x &7[BUST] &8- &f$" + moneyFormat.format(CrashAPI.getPlayerFromCrashGame(player, crashGame).getMoney()));
                }
            });
            ItemStack stats = new ItemBuilder(Material.SIGN,
                    "&cCrash Statistics").setLore(loreLines).colorize().build();
            this.lootboxMenu.setItem(3, 1, new GuiItem(stats));
            */
        }
        this.crashInventory.updateItem(1, 5, new GuiItem(info));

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
