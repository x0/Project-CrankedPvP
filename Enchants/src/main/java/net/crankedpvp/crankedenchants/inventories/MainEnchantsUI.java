package net.crankedpvp.crankedenchants.inventories;

import dev.triumphteam.gui.guis.GuiItem;
import dev.triumphteam.gui.guis.PaginatedGui;
import lombok.Getter;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

@Getter
public class MainEnchantsUI {
    private PaginatedGui enchantsGUI;

    public MainEnchantsUI() {
        this.enchantsGUI = new PaginatedGui(1, 9, "Cranked Enchants");
        this.enchantsGUI.setDefaultClickAction(event -> event.setCancelled(true));
        enchantsGUI.setItem(3, new GuiItem(getEnchantsByRarityItem(), event -> {
            EnchantsRarityUI enchantsGUI = new EnchantsRarityUI();
            enchantsGUI.getEnchantsTypeUI().open(event.getWhoClicked());
        }));

        enchantsGUI.setItem(5, new GuiItem(getEnchantsByItemItem(), event -> {
            EnchantsItemUI enchantsGUI = new EnchantsItemUI();
            enchantsGUI.getEnchantsItemUI().open(event.getWhoClicked());

        }));
    }

    public ItemStack getEnchantsByRarityItem() {
        return new ItemBuilder(Material.BOOK, "&d&lEnchants by Rarity", "&7Click to view all enchants based on rarity.").colorize().build();

    }

    public ItemStack getEnchantsByItemItem() {
        return new ItemBuilder(Material.DIAMOND_CHESTPLATE, "&b&lEnchants by Item", "&7Click to view all enchants based on item.").colorize().build();
    }
}
