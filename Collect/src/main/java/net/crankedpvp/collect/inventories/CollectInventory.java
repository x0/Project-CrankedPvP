package net.crankedpvp.collect.inventories;


import com.mysql.jdbc.TimeUtil;
import dev.triumphteam.gui.guis.GuiItem;
import dev.triumphteam.gui.guis.PaginatedGui;
import net.crankedpvp.collect.CollectPlugin;
import net.crankedpvp.collect.struct.CollectCategory;
import net.crankedpvp.collect.struct.PlayerCollect;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class CollectInventory {
    private final PaginatedGui collectUI;

    public PaginatedGui getCollectUI() {
        return this.collectUI;
    }

    public CollectInventory(Player player) {
        this.collectUI = new PaginatedGui(6, 45, "Collect Menu");
        collectUI.setDefaultClickAction(event -> {
            event.setCancelled(true);
        });


        collectUI.setItem(6, 1, new GuiItem(createPreviousItem(), event -> {
            collectUI.previous();
            event.setCancelled(true);
        }));

        collectUI.setItem(6, 9, new GuiItem(createNextItem(), event -> {
            collectUI.next();
            event.setCancelled(true);
        }));

        collectUI.getFiller().fillBottom(new GuiItem(createFillerItem()));

        PlayerCollect collect = CollectPlugin.getInstance().getCollectManager().getOrCreate(player.getUniqueId().toString());
        List<CollectCategory> categories = collect.getCategories();
        for (CollectCategory cat : categories) {
            collectUI.addItem(new GuiItem(getCategoryItem(player, cat), event -> {
                if (event.getClick() == ClickType.SHIFT_RIGHT) {
                    CollectPlugin.getInstance().getCollectManager().removeCategoryFromCache(player.getUniqueId().toString(), cat);
                    player.playSound(player.getLocation(), Sound.ANVIL_BREAK, 1f, 1f);
                    CollectInventory collectInventory = new CollectInventory(player);
                    collectInventory.getCollectUI().open(player);
                    player.sendMessage(CC.translate("&cRemoved the collect inventory."));
                } else {
                    new CategoryInventory(player, cat).getCollectUI().open(player);
                }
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

    private ItemStack getCategoryItem(Player player, CollectCategory cat) {
        return new ItemBuilder(cat.getType().getMaterial(), CC.translate(cat.getName()), CC.translate(""), CC.translate("&aLeft-Click&7 to open inventory"), CC.translate("&cSHIFT Right-Click&7 to remove inventory"), "", CC.translate("&6Expires in&7: &f") +
                ((cat.getTimeCollected() + 259200000) - System.currentTimeMillis() <= 0 ? "Now" : fancy((cat.getTimeCollected() + 259200000) - System.currentTimeMillis()))).build();
    }




    public String fancy(long seconds) {
        seconds = seconds/1000;
        int days = (int) TimeUnit.SECONDS.toDays(seconds);
        long hours = TimeUnit.SECONDS.toHours(seconds) - (days * 24L);
        long minute = TimeUnit.SECONDS.toMinutes(seconds) - (TimeUnit.SECONDS.toHours(seconds) * 60);
        long second = TimeUnit.SECONDS.toSeconds(seconds) - (TimeUnit.SECONDS.toMinutes(seconds) * 60);

        return days + "d " + hours + "h " + minute + "m " + second + "s ";

    }
}
