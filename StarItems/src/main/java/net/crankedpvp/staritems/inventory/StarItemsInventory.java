package net.crankedpvp.staritems.inventory;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import lombok.Getter;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.HookUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.staritems.StarItemsAPI;
import net.crankedpvp.staritems.StarItemsPlugin;
import net.crankedpvp.staritems.struct.StarItem;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.Collection;

public class StarItemsInventory {

    private final Gui starItemsInventory;

    public Gui getUI() {
        return this.starItemsInventory;
    }

    Collection<StarItem> starItems = StarItemsPlugin.getInstance().getStarItemManager().getStarItems();

    public StarItemsInventory() {
        this.starItemsInventory = new Gui(6, "Cranked Star Items");
        this.starItemsInventory.setDefaultClickAction(event -> event.setCancelled(true));
        this.starItemsInventory.getFiller().fillBorder(new GuiItem(createFillerItem()));
        this.starItemsInventory.updateItem(6, 5, new GuiItem(createExitItem(), event -> event.getWhoClicked().closeInventory()));
        this.starItemsInventory.updateItem(1, 5, new GuiItem(createInformationItem()));

        for(StarItem starItem : starItems) {
            this.starItemsInventory.addItem(new GuiItem(starItem.buildItem(), event -> {
                if(event.getWhoClicked().hasPermission("cranked.admin")) event.getWhoClicked().getInventory().addItem(starItem.buildItem());
            }));
        }

    }

    private ItemStack createExitItem() {
        ItemStack item = new ItemStack(Material.BED);
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(CC.translate("&cExit Star Items Menu"));
        item.setItemMeta(meta);
        return item;
    }

    private ItemStack createInformationItem() {
        return new ItemBuilder(Material.BOOK, "&d&lStar Items",
                "&7Star Items are physical, applyable",
                "&7items which exhibit a visual override.",
                "",
                "&7They can only be applied to",
                "&7helmets, however are very powerful."
        )
                .colorize().build();
    }

    private ItemStack createFillerItem() {
        ItemStack item = new ItemStack(Material.STAINED_GLASS_PANE, 1, DyeColor.GRAY.getData());
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(" ");
        item.setItemMeta(meta);
        return item;
    }
}
