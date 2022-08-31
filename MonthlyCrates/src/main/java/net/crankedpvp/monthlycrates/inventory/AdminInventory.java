package net.crankedpvp.monthlycrates.inventory;

import dev.triumphteam.gui.guis.GuiItem;
import dev.triumphteam.gui.guis.PaginatedGui;
import net.crankedpvp.monthlycrates.MonthlyCratesPlugin;
import net.crankedpvp.monthlycrates.struct.MonthlyCrate;
import net.crankedpvp.monthlycrates.utils.ItemBuilder;
import net.crankedpvp.monthlycrates.utils.Utils;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.Map;

public class AdminInventory {
    private final PaginatedGui adminInventory;

    public PaginatedGui getUI() {
        return this.adminInventory;
    }

    Map<String, MonthlyCrate> monthlyCrateMap = MonthlyCratesPlugin.getInstance().getMonthlyCrateManager().getMonthlyCrates();

    public AdminInventory(Player player) {
        this.adminInventory = new PaginatedGui(6, 36, "Cranked Monthly Crates");
        this.adminInventory.setDefaultClickAction(event -> event.setCancelled(true));
        this.adminInventory.getFiller().fillBottom(new GuiItem(createFillerItem()));
        ItemStack prevPage = new ItemBuilder(Material.ARROW, "&c<- Previous Page", "&7Right-Click&7 to go to the previous page.").colorize().build();
        ItemStack nextPage = new ItemBuilder(Material.ARROW, "&aNext Page ->", "&7Right-Click&7 to go to the next page.").colorize().build();
        this.adminInventory.setItem(6, 1, new GuiItem(prevPage, event -> {
            this.adminInventory.previous();
            event.setCancelled(true);
        }));
        this.adminInventory.setItem(6, 9, new GuiItem(nextPage, event -> {
            this.adminInventory.next();
            event.setCancelled(true);
        }));
        for (MonthlyCrate monthlyCrate : this.monthlyCrateMap.values()) {
            ItemStack item = monthlyCrate.createMonthlyCrate(1, player);
            this.adminInventory.addItem(new GuiItem(item, event -> {
                if(player.hasPermission("monthlycrate.*")) player.getInventory().addItem(item);
            }));
        }
    }

    private ItemStack createFillerItem() {
        ItemStack item = new ItemStack(Material.STAINED_GLASS_PANE, 1, DyeColor.GRAY.getData());
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(Utils.fixColor("&cCranked&fPvP"));
        item.setItemMeta(meta);
        return item;
    }
}
