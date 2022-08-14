package net.crankedpvp.gambling;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.gambling.bombs.inventory.BombsInformationInventory;
import net.crankedpvp.gambling.crash.inventory.CrashInventory;
import net.crankedpvp.gambling.mines.inventory.MinesInformationInventory;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class GamblingInventory {


    private final Gui mineInventory;

    public Gui getUI() {
        return this.mineInventory;
    }


    public GamblingInventory(Player player) {
        this.mineInventory = new Gui(1, "Cranked Gambling");
        this.mineInventory.setDefaultClickAction(event -> event.setCancelled(true));
        ItemBuilder crashBuilder = new ItemBuilder(Material.NETHER_STAR, "&c&lCrash",
                "&7Click to enter the crash menu");
        ItemBuilder bombsBuilder = new ItemBuilder(Material.TNT, "&4&lBombs",
                "&7Click to enter the bombs menu");
        ItemBuilder minesBuilder = new ItemBuilder(Material.STONE_PLATE, "&e&lMines",
                "&7Click to enter the mines menu");

        ItemBuilder coinflipBuilder = new ItemBuilder(Material.GOLD_INGOT, "&b&lCoinflip",
                "&7Click to enter the coinflip menu");
        ItemBuilder jackpotBuilder = new ItemBuilder(Material.DOUBLE_PLANT, "&6&lJackpot",
                "&7Click to enter the jackpot menu");

        this.mineInventory.addItem(new GuiItem(crashBuilder.colorize().build(), event -> {
            CrashInventory crashInventory = new CrashInventory(player);
            crashInventory.getUI().open(player);
        }));
        this.mineInventory.addItem(new GuiItem(bombsBuilder.colorize().build(), event -> {
            BombsInformationInventory bombsInformationInventory = new BombsInformationInventory(player);
            bombsInformationInventory.getUI().open(player);
        }));
        this.mineInventory.addItem(new GuiItem(minesBuilder.colorize().build(), event -> {
            MinesInformationInventory minesInformationInventory = new MinesInformationInventory(player);
            minesInformationInventory.getUI().open(player);
        }));

        this.mineInventory.addItem(new GuiItem(coinflipBuilder.colorize().build()));
        this.mineInventory.addItem(new GuiItem(jackpotBuilder.colorize().build()));


        this.mineInventory.setItem(8, new GuiItem(createExitItem(), event -> player.closeInventory()));
    }

    private ItemStack createExitItem() {
        return new ItemBuilder(Material.FENCE_GATE, "&cExit gambling menu").colorize().build();
    }
}
