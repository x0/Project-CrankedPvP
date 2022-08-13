package net.crankedpvp.gambling.crash.inventory;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.gambling.GamblingPlugin;
import net.crankedpvp.gambling.crash.manager.CrashManager;
import org.bukkit.Bukkit;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.text.DecimalFormat;
import java.util.LinkedList;

public class CrashInventory {

    private static final DecimalFormat decimalFormat = new DecimalFormat("#.##");
    private static  final DecimalFormat moneyFormat = new DecimalFormat("#,###.00");

    private final CrashManager crashManager = GamblingPlugin.getInstance().getCrashManager();


    private final Gui lootboxMenu;

    public Gui getUI() {
        return this.lootboxMenu;
    }


    public CrashInventory(Player player) {
        crashManager.getPlayersWithCrashInventoryGUIOpen().add(player);
        this.lootboxMenu = new Gui(6, "Cranked Crash");
        this.lootboxMenu.setDefaultClickAction(event -> event.setCancelled(true));
        this.lootboxMenu.getFiller().fillBorder(new GuiItem(createFillerItem()));
        this.lootboxMenu.setCloseGuiAction(inventoryCloseEvent -> crashManager.getPlayersWithCrashInventoryGUIOpen().remove(player));
        ItemStack info = new ItemBuilder(Material.BOOK_AND_QUILL,
                "&cCrash Gambling",
                "&7Crash is a gambling game where",
                "&7a crash &cmultiplier &7quickly &fincreases",
                "&7starting at &c1.00x. &7The multiplier (if you cash",
                "&7out), determines how much &aprofit &7you make!",
                "",
                "&cBe careful, &7the game can &cend &7at any time,",
                "&7and if you haven't &fcashed out &7by then",
                "&7you get &cnothing."
        ).colorize().build();

        ItemBuilder itemBuilder = new ItemBuilder(Material.REDSTONE,
                "&cLast 10 Crashes");

        for (int crashNumber = this.crashManager.getRecentCrashes().size(); crashNumber > 1; crashNumber--) {
            double crash = this.crashManager.getRecentCrashes().get(crashNumber-1);
            String line = crash > 1.98 ? "&fCrash #" + (crashNumber-1) + ": &a" + decimalFormat.format(crash) + "x" : "&fCrash #" + (crashNumber-1) + ": &c" + decimalFormat.format(crash) + "x";
            itemBuilder.addLoreLine(line);
        }

        this.lootboxMenu.setItem(3, 9, new GuiItem(itemBuilder.colorize().build()));


        if(crashManager.getPlayerCrashGraphMap().containsKey(player.getUniqueId()) && !crashManager.getPlayerCrashGraphMap().get(player.getUniqueId()).getCrashGames().isEmpty()) {

            ItemStack stats = new ItemBuilder(Material.SIGN,
                    "&cCrash Statistics",
                    "&7Click to view stats").colorize().build();
            this.lootboxMenu.setItem(3, 1, new GuiItem(stats, event -> {
                player.closeInventory();
                crashManager.getPlayersWithCrashInventoryGUIOpen().remove(player);
                StatsInventory statsInventory = new StatsInventory(player);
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
        this.lootboxMenu.updateItem(1, 5, new GuiItem(info));

        updateCrashStar(this.crashManager.getCurrentCrashX());
    }

    public void updateCrashStar(double newCrashAmount) {
        if(!crashManager.isActive()) {

            String crashStarName = "&cA new crash game will start soon...";

            ItemStack crashStar = new ItemBuilder(Material.BARRIER,
                    crashStarName).colorize().build();

            this.lootboxMenu.updateItem(49, new GuiItem(crashStar));
            return;
        }

        String crashStarName = newCrashAmount < 1.98
                ? "&fCashout: &c" + decimalFormat.format(newCrashAmount) + "x"
                : "&fCashout: &a" + decimalFormat.format(newCrashAmount) + "x";


        ItemStack crashStar = new ItemBuilder(Material.NETHER_STAR,
                crashStarName).colorize().build();
        this.lootboxMenu.updateItem(49, new GuiItem(crashStar));
    }

    private ItemStack createFillerItem() {
        ItemStack item = new ItemStack(Material.STAINED_GLASS_PANE, 1, DyeColor.GRAY.getData());
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(CC.translate("&cCranked&fPvP"));
        item.setItemMeta(meta);
        return item;
    }


}
