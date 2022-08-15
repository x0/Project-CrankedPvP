package net.crankedpvp.gambling.roulette.inventory;

import dev.triumphteam.gui.components.GuiType;
import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import net.crankedpvp.crankedutils.utils.EconomyUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class RouletteColourSelectionInventory {


    private final Gui mineInventory;

    public Gui getUI() {
        return this.mineInventory;
    }


    public RouletteColourSelectionInventory(Player player, double bet) {
        this.mineInventory = new Gui(GuiType.HOPPER, "Roulette Colour Selection");
        this.mineInventory.setDefaultClickAction(event -> event.setCancelled(true));

        ItemBuilder blackBuilder = new ItemBuilder(Material.WOOL, 1, (short) 15,
                "&f&lBLACK",
                "&7CLick to select black (ohze)",
                "");
        ItemBuilder redBuilder = new ItemBuilder(Material.WOOL, 1, (short) 14,
                "&f&lRED",
                "&7CLick to select red (ben)",
                "");
        ItemBuilder greenBuilder = new ItemBuilder(Material.WOOL, 1, (short) 5,
                "&f&lGREEN",
                "&7CLick to select green (bob)",
                "");
        this.mineInventory.setItem(1, new GuiItem(blackBuilder.colorize().build(), event -> {
            if(! EconomyUtils.hasBalance(player, bet)) player.closeInventory();
            //open game inv
        }));
        this.mineInventory.setItem(2, new GuiItem(greenBuilder.colorize().build(), event -> {
            if(! EconomyUtils.hasBalance(player, bet)) player.closeInventory();
            //open game inv
        }));
        this.mineInventory.setItem(3, new GuiItem(redBuilder.colorize().build(), event -> {
            if(! EconomyUtils.hasBalance(player, bet)) player.closeInventory();
            //open game inv
        }));
        this.mineInventory.setItem(4, new GuiItem(createExitItem(), event -> player.closeInventory()));
        this.mineInventory.setItem(0, new GuiItem(createExitItem(), event -> player.closeInventory()));
    }

    private ItemStack createExitItem() {
        return new ItemBuilder(Material.FENCE_GATE, "&cExit roulette menu").colorize().build();
    }
}
