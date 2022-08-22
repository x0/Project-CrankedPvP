package net.crankedpvp.crankedenchants.inventories;

import dev.triumphteam.gui.guis.GuiItem;
import dev.triumphteam.gui.guis.PaginatedGui;
import lombok.Getter;
import net.crankedpvp.crankedenchants.gkits.Gkit;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public class GkitPreviewUI {

    @Getter
    public PaginatedGui gKitPreviewUI;

    public GkitPreviewUI(Gkit gkit) {
        this.gKitPreviewUI = new PaginatedGui(4, 36, gkit.getName() + " Gkit Preview");
        this.gKitPreviewUI.setDefaultClickAction(event -> event.setCancelled(true));
        this.gKitPreviewUI.setItem(3, 6, new GuiItem(new ItemBuilder(Material.BARRIER).setName("&cGo Back").colorize().build(), event -> {
            event.getWhoClicked().closeInventory();
            PaginatedGui gui = new GkitsUI().getGkitsUI();
            gui.open(event.getWhoClicked());
        }));
        for (ItemStack item : gkit.getItems()) {
            gKitPreviewUI.addItem(new GuiItem(item));
        }
        this.gKitPreviewUI.getFiller().fillBottom(new GuiItem(new ItemBuilder(Material.STAINED_GLASS_PANE).setName("&7").colorize().setDurability((short) 7).build()));

    }
}
