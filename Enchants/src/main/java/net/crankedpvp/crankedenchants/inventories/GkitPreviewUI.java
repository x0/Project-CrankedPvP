package net.crankedpvp.crankedenchants.inventories;

import dev.triumphteam.gui.guis.GuiItem;
import dev.triumphteam.gui.guis.PaginatedGui;
import lombok.Getter;
import net.crankedpvp.crankedenchants.CrankedEnchants;
import net.crankedpvp.crankedenchants.gkits.Gkit;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class GkitPreviewUI {

    @Getter
    public PaginatedGui gKitPreviewUI;

    public GkitPreviewUI(Gkit gkit, Player player) {
        this.gKitPreviewUI = new PaginatedGui(4, 36, gkit.getName() + " Gkit Preview");
        this.gKitPreviewUI.setDefaultClickAction(event -> event.setCancelled(true));
        this.gKitPreviewUI.setCloseGuiAction(event -> Bukkit.getScheduler().runTaskLater(CrankedEnchants.getInstance(), () -> {
            GkitsUI gkitsUI = new GkitsUI(player);
            gkitsUI.getGkitsUI().open(event.getPlayer());
        }, 1L));
        this.gKitPreviewUI.setItem(4, 5, new GuiItem(new ItemBuilder(Material.BARRIER).setName("&cGo Back").colorize().build(), event -> {
            event.getWhoClicked().closeInventory();
            PaginatedGui gui = new GkitsUI(player).getGkitsUI();
            gui.open(event.getWhoClicked());
        }));
        for (ItemStack item : gkit.getItems()) {
            gKitPreviewUI.addItem(new GuiItem(item));
        }
        this.gKitPreviewUI.getFiller().fillBottom(new GuiItem(new ItemBuilder(Material.STAINED_GLASS_PANE).setName("&7").colorize().setDurability((short) 7).build()));

    }
}
