package net.crankedpvp.staritems.inventory;

import dev.triumphteam.gui.guis.GuiItem;
import dev.triumphteam.gui.guis.PaginatedGui;
import lombok.Getter;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;

public class GoldenKnivedInventory {
    @Getter
    private final PaginatedGui gui;
    public GoldenKnivedInventory(Player toView) {
        this.gui = new PaginatedGui(5, 54, toView.getName() + "'s Inventory");
        this.gui.setDefaultClickAction(event -> event.setCancelled(true));
        ItemStack[] items = toView.getInventory().getContents();
        for (int i = 0; i < 36; i++) {
            if (items[i] != null)
                gui.setItem(i, new GuiItem(items[i]));
        }
        gui.setItem(36, getFillterItem());
        gui.setItem(37, getFillterItem());
        gui.setItem(40, getFillterItem());
        gui.setItem(43, getFillterItem());
        gui.setItem(44, getFillterItem());

        PlayerInventory oldInv = toView.getInventory();
        if (oldInv.getHelmet() != null)
            gui.setItem(38, new GuiItem( oldInv.getHelmet()));
        if (oldInv.getChestplate() != null)
            gui.setItem(39, new GuiItem(oldInv.getChestplate()));
        if (oldInv.getLeggings() != null)
            gui.setItem(41, new GuiItem(oldInv.getLeggings()));
        if (oldInv.getBoots() != null)
            gui.setItem(42, new GuiItem(oldInv.getBoots()));
    }

    public GuiItem getFillterItem() {
        return new GuiItem(new ItemBuilder(Material.STAINED_GLASS_PANE, 1, (byte)7, "&7 ").colorize().build());
    }
}
