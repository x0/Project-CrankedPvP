package net.crankedpvp.collect.inventories;


import dev.triumphteam.gui.guis.GuiItem;
import dev.triumphteam.gui.guis.PaginatedGui;
import net.crankedpvp.collect.CollectPlugin;
import net.crankedpvp.collect.struct.CollectCategory;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.List;

public class CategoryInventory {
    private final PaginatedGui categoryInventory;

    public PaginatedGui getCollectUI() {
        return this.categoryInventory;
    }

    public CategoryInventory(Player player, CollectCategory category) {
        this.categoryInventory = new PaginatedGui(6, 45, CC.translate(category.getName()));
        categoryInventory.setDefaultClickAction(event -> {
            event.setCancelled(true);
        });
        categoryInventory.getFiller().fillBottom(new GuiItem(createFillerItem()));




        categoryInventory.setItem(6, 1, new GuiItem(createPreviousItem(), event -> {
            int pageNum = categoryInventory.getCurrentPageNum();
            PaginatedGui inventory= new CategoryInventory(player, category).getCollectUI();
            inventory.open(player, pageNum);
            inventory.previous();
            event.setCancelled(true);
        }));

        categoryInventory.setItem(6, 9, new GuiItem(createNextItem(), event -> {
            int pageNum = categoryInventory.getCurrentPageNum();
            PaginatedGui inventory= new CategoryInventory(player, category).getCollectUI();
            inventory.open(player, pageNum);
            inventory.next();

            event.setCancelled(true);
        }));



        categoryInventory.setItem(6, 5, new GuiItem(new ItemBuilder(Material.BED, CC.translate("&c&lMain Menu"), CC.translate("&7Click to go to the main menu")).build(), event -> {
                    CollectInventory collectInventory = new CollectInventory(player);
                    collectInventory.getCollectUI().open(player);
                })
        );


        for (ItemStack item : category.getItems()) {
            categoryInventory.addItem(new GuiItem(item, event -> {


                if (player.getInventory().firstEmpty() == -1) {
                    player.sendMessage(CC.translate("&c&l(!)&c Please clear some inventory space and try again!"));
                    event.setCancelled(true);
                    return;
                }


                player.getInventory().addItem(item);
                categoryInventory.getInventory().remove(event.getCurrentItem());
                category.setItems(category.removeItem(item));


                if (category.onlyContainsAir()) {
                    categoryInventory.close(player);
                    CollectPlugin.getInstance().getCollectManager().removeCategoryFromCache(player.getUniqueId().toString(), category);
                    player.playSound(player.getLocation(), Sound.ANVIL_BREAK, 1f, 1f);
                    new CollectInventory(player).getCollectUI().open(player);
                }
                event.setCancelled(true);
                player.playSound(player.getLocation(), Sound.ORB_PICKUP, 1.0F, 0.9F);

            }));
        }
    }

    public ItemStack createPreviousItem() {
        return new ItemBuilder(Material.ARROW, CC.translate("&c<- Previous Page"), "&7Right-Click&7 to go to the previous page.").colorize().build();
    }
    public ItemStack createNextItem() {
        return new ItemBuilder(Material.ARROW, CC.translate("&aNext Page ->"), "&7Right-Click&7 to go to the next page.").colorize().build();

    }
    public ItemStack createFillerItem() {
        return new ItemBuilder(new ItemStack(Material.STAINED_GLASS_PANE, 1, DyeColor.GRAY.getData())).setName("&7").colorize().build();
    }

    public static boolean isInvEmpty(Inventory inv) {
        for (ItemStack item : inv.getContents()) {
            if (item != null) {
                return false;
            }
        }
        return true;
    }
}
