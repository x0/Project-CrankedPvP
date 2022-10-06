package net.crankedpvp.help.inventory.player;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import lombok.Getter;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class StartHelpInventory {

    @Getter
    private final Gui startingHelpInventory;
    private final Player player;

    public StartHelpInventory(Player player) {
        this.player = player;
        this.startingHelpInventory = new Gui(6, "PvP Help Menu");
        this.startingHelpInventory.setDefaultClickAction(event -> event.setCancelled(true));
        this.startingHelpInventory.getFiller().fillBorder(new GuiItem(setupFillerItem()));

        this.setupInformationItem();
        this.setupGoBackButton();
        this.setupKitsButton();
        this.setupGkitsButton();
    }

    private void setupKitsButton() {
        ItemBuilder itemBuilder = new ItemBuilder(Material.DIAMOND_CHESTPLATE, "&b&lKits",
                "&7Kits are small &fsets of items &7that you",
                "&7can claim through a &erank &7or permission",
                "",
                "&7The most common kits are &e'Rank Kits'.",
                "&7These kits give you very simple starting",
                "&7items based on the rank you currently have",
                "&7on the server",
                "",
                "&a&l(!) &f&nClick&r &fto view ALL kits");
        this.startingHelpInventory.addItem(new GuiItem(itemBuilder.colorize().build(), event -> {
            this.player.closeInventory();
            this.player.performCommand("kit");
        }));
    }

    private void setupGkitsButton() {
        ItemBuilder itemBuilder = new ItemBuilder(Material.GOLD_HELMET, "&6&lGod Kits &7(G-Kits)",
                "&7G-Kits are small &fsets of items &7that you",
                "&7can claim after unlocking them from the store",
                "&7or from obtaining the g-kit gem in game.",
                "",
                "&7G-Kits are a more &cpowerful &7variant of kits",
                "&7They often include 'Custom Enchanted' armor",
                "&7sets/pieces.",
                "",
                "&a&l(!) &f&nClick&r &fto view ALL g-kits");
        this.startingHelpInventory.addItem(new GuiItem(itemBuilder.colorize().build(), event -> {
            this.player.closeInventory();
            this.player.performCommand("gkit");
        }));
    }

    private void setupGoBackButton() {
        ItemBuilder itemBuilder = new ItemBuilder(Material.REDSTONE, "&cGo Back", "&7Click here to return to",
                "&7the previous inventory");
        this.startingHelpInventory.setItem(6, 1, new GuiItem(itemBuilder.colorize().build(), event -> {
            this.player.closeInventory();
            HelpInventory helpInventory = new HelpInventory(this.player);
            helpInventory.getHelpMenuInventory().open(this.player);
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
