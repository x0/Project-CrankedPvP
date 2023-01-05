package net.crankedpvp.envoys.inventory;

import dev.triumphteam.gui.guis.GuiItem;
import dev.triumphteam.gui.guis.PaginatedGui;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.loottable.LootTableAPI;
import net.crankedpvp.loottable.struct.LootTableType;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.Objects;

public class LootPreviewInventory {

    private final PaginatedGui envoyLootPreviewInventory;

    public PaginatedGui getUI() {
        return this.envoyLootPreviewInventory;
    }


    public LootPreviewInventory() {

        this.envoyLootPreviewInventory = new PaginatedGui(6, 28, "Envoy Loot");
        this.envoyLootPreviewInventory.setDefaultClickAction(event -> event.setCancelled(true));
        this.envoyLootPreviewInventory.getFiller().fillBorder(new GuiItem(createFillerItem()));
        ItemStack prevPage = new ItemBuilder(Material.ARROW, "&c<- Previous Page", "&7Right-Click&7 to go to the previous page.").colorize().build();
        ItemStack nextPage = new ItemBuilder(Material.ARROW, "&aNext Page ->", "&7Right-Click&7 to go to the next page.").colorize().build();
        this.envoyLootPreviewInventory.setItem(6, 1, new GuiItem(prevPage, event -> {
            this.envoyLootPreviewInventory.previous();
            event.setCancelled(true);
        }));
        this.envoyLootPreviewInventory.setItem(6, 9, new GuiItem(nextPage, event -> {
            this.envoyLootPreviewInventory.next();
            event.setCancelled(true);
        }));


        this.envoyLootPreviewInventory.updateItem(6, 5, new GuiItem(new ItemBuilder(Material.BED, "&cReturn to Slot Bot").colorize().build(), event -> {
            event.getWhoClicked().closeInventory();
            EnvoyInventory envoyInventory = new EnvoyInventory();
            envoyInventory.getUI().open(event.getWhoClicked());
        }));


        LootTableAPI.getAllLootFromLootTable(LootTableType.ENVOY).stream()
                .filter(Objects::nonNull)
                .filter(ItemStack::hasItemMeta)
                .forEach(itemStack -> this.envoyLootPreviewInventory.addItem(new GuiItem(itemStack, event -> {
                    if(event.getWhoClicked().hasPermission("cranked.admin")) event.getWhoClicked().getInventory().addItem(itemStack);
                })));
        ;
    }

    private ItemStack createFillerItem() {
        ItemStack item = new ItemStack(Material.STAINED_GLASS_PANE, 1, DyeColor.GRAY.getData());
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(CC.translate("&cCranked&fPvP"));
        item.setItemMeta(meta);
        return item;
    }
}
