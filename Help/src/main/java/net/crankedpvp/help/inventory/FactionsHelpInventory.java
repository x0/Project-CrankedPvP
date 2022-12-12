package net.crankedpvp.help.inventory;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import lombok.Getter;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.help.HelpPlugin;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public class FactionsHelpInventory {

    @Getter
    private final Gui factionsHelpInventory;

    public FactionsHelpInventory() {
        this.factionsHelpInventory = new Gui(6, "Factions Help Menu");
        this.factionsHelpInventory.setDefaultClickAction(event -> event.setCancelled(true));
        this.factionsHelpInventory.getFiller().fillBorder(new GuiItem(setupFillerItem()));

        this.setupInformationItem();
        this.setupGoBackButton();
    }

    private void setupGoBackButton() {
        ItemBuilder itemBuilder = new ItemBuilder(Material.REDSTONE, "&cGo Back", "&7Click here to return to",
                "&7the previous inventory");
        this.factionsHelpInventory.setItem(6, 1, new GuiItem(itemBuilder.colorize().build(), event -> {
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
        ItemBuilder itemBuilder = new ItemBuilder(Material.BOOK, "&6&lFactions Help Menu",
                "&7This inventory will guide you through",
                "&7the use of &f'Factions' &7on the server",
                "",
                "&7If you get stuck, or this menu does",
                "&7not give a sufficient amount of",
                "&7information, feel free to open a",
                "&7support ticket in the cranked discord",
                "",
                "&fDiscord: &7discord.gg/crankedpvp");
        this.factionsHelpInventory.setItem(1, 5, new GuiItem(itemBuilder.colorize().build()));
    }
}
