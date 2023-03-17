package net.crankedpvp.crankedenchants.inventories;

import dev.triumphteam.gui.guis.BaseGui;
import dev.triumphteam.gui.guis.GuiItem;
import dev.triumphteam.gui.guis.PaginatedGui;
import lombok.Getter;
import net.crankedpvp.crankedenchants.CrankedEnchants;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedenchants.struct.items.BookBuilder;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import java.util.List;

@Getter
public class EnchantsUI {
    private final PaginatedGui enchantsGUI;

    public EnchantsUI(BaseGui previousGUI, List<Enchantment> enchants) {
        this.enchantsGUI = new PaginatedGui(6, 54, "Enchants");

        this.enchantsGUI.setDefaultClickAction(event -> event.setCancelled(true));

        this.enchantsGUI.setCloseGuiAction(event -> {
                    Bukkit.getScheduler().runTaskLater(CrankedEnchants.getInstance(), () -> {
                        previousGUI.open(event.getPlayer());
                    }, 3L);
                }
        );

        ItemStack prevPage = (new ItemBuilder(Material.ARROW, "&c<- Previous Page", "&7Right-Click&7 to go to the previous page.")).colorize().build();
        ItemStack nextPage = (new ItemBuilder(Material.ARROW, "&aNext Page ->", "&7Right-Click&7 to go to the next page.")).colorize().build();
        this.enchantsGUI.setItem(6, 3, new GuiItem(prevPage, event -> enchantsGUI.previous()));
        this.enchantsGUI.setItem(6, 7, new GuiItem(nextPage, event -> enchantsGUI.next()));
        this.enchantsGUI.setItem(6, 5, new GuiItem(new ItemBuilder(Material.BARRIER).setName("&cGo Back").colorize().build(), event -> {
            event.getWhoClicked().closeInventory();
            previousGUI.open(event.getWhoClicked());
            event.setCancelled(true);
        }));
        this.enchantsGUI.getFiller().fillBottom(new GuiItem(new ItemBuilder(Material.STAINED_GLASS_PANE).setName("&7").colorize().setDurability((short) 7).build()));

        for (Enchantment enchantment : enchants) {
            ItemStack itemStack = new BookBuilder(enchantment, enchantment.getMax()).setDestroyRate(100).setSuccessRate(100).build();
            this.enchantsGUI.addItem(new GuiItem(itemStack, event -> {
                if(event.getWhoClicked().hasPermission("cranked.admin")) event.getWhoClicked().getInventory().addItem(itemStack);
            }));
        }
    }


}
