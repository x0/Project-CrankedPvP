package net.crankedpvp.help.inventory;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import lombok.Getter;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.help.HelpPlugin;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class StartHelpInventory {

    @Getter
    private final Gui startingHelpInventory;

    public StartHelpInventory() {
        this.startingHelpInventory = new Gui(6, "PvP Help Menu");
        this.startingHelpInventory.setDefaultClickAction(event -> event.setCancelled(true));
        this.startingHelpInventory.getFiller().fillBorder(new GuiItem(setupFillerItem()));

        this.setupInformationItem();
        this.setupGoBackButton();

        this.setupKitsButton();
        this.setupGKitsButton();

        this.setupGrindingButton();
    }

    private void setupGrindingButton() {
        ItemBuilder itemBuilder = new ItemBuilder(Material.BLAZE_ROD, "&6&lBlaze Grinding",
                "&7Blaze grinding is where you kill",
                "&7blazes and receive keys, money, and",
                "&7exp in return.",
                "",
                "&7To get started, do the following;",
                "&7- Open your starter bundle",
                "&7- Execute /wild (or fly to an open space)",
                "&7- Place a chunk buster down",
                "&7- Place your blaze spawners down",
                "&7- Kill blazes repetitively",
                "&7- More kills -> more loot");
        this.startingHelpInventory.addItem(new GuiItem(itemBuilder.colorize().build()));
    }

    private void setupKitsButton() {
        ItemBuilder itemBuilder = new ItemBuilder(Material.DIAMOND_CHESTPLATE, "&b&lKits",
                "&7Kits are small &fsets of items &7that you",
                "&7can claim through a &erank &7or permission",
                "",
                "&7When you first join the server, you will be",
                "&7able to access and claim the default kit. This",
                "&7is not a powerful kit however it will give you",
                "&7basic items which allow you to progress quickly",
                "",
                "&7The most common kits are &e'Rank Kits'.",
                "&7These kits give you very simple starting",
                "&7items based on the rank you currently have",
                "&7on the server",
                "",
                "&a&l(!) &f&nClick&r &fto view ALL kits");
        this.startingHelpInventory.addItem(new GuiItem(itemBuilder.colorize().build(), event -> {
            event.getWhoClicked().closeInventory();
            ((Player) event.getWhoClicked()).performCommand("kit");
        }));
    }

    private void setupGKitsButton() {
        ItemBuilder itemBuilder = new ItemBuilder(Material.GOLD_HELMET, "&c&lGodly Kits",
                "&7Godly Kits, or more commonly known as 'gkits',",
                "&7are better sets of items which increase efficiency",
                "",
                "&7An example of a godly kit is an enchanted set of armor,",
                "&7exceptionally fast tools and alchemist styled items",
                "",
                "&a&l(!) &f&nClick&r &fto view ALL gkits");
        this.startingHelpInventory.addItem(new GuiItem(itemBuilder.colorize().build(), event -> {
            event.getWhoClicked().closeInventory();
            ((Player) event.getWhoClicked()).performCommand("gkit");
        }));
    }

    private void setupGoBackButton() {
        ItemBuilder itemBuilder = new ItemBuilder(Material.REDSTONE, "&cGo Back", "&7Click here to return to",
                "&7the previous inventory");
        this.startingHelpInventory.setItem(6, 1, new GuiItem(itemBuilder.colorize().build(), event -> {
            event.getWhoClicked().closeInventory();
            HelpInventory helpInventory = HelpPlugin.getInstance().getInventoryManager().getHelpInventory();
            helpInventory.getHelpMenuInventory().open(event.getWhoClicked());
        }));
    }

    private ItemStack setupFillerItem() {
        return new ItemBuilder(Material.STAINED_GLASS_PANE, 1, DyeColor.BLACK.getWoolData(), "&cCranked&fPvP")
                .colorize()
                .build();
    }

    private void setupInformationItem() {
        ItemBuilder itemBuilder = new ItemBuilder(Material.BOOK, "&a&lStarting Help Menu",
                "&7This inventory will guide you through",
                "&7the starting features on the server",
                "",
                "&7If you get stuck, or this menu does",
                "&7not give a sufficient amount of",
                "&7information, feel free to open a",
                "&7support ticket in the cranked discord",
                "",
                "&fDiscord: &7discord.gg/crankedpvp");
        this.startingHelpInventory.setItem(1, 5, new GuiItem(itemBuilder.colorize().build()));
    }
}
