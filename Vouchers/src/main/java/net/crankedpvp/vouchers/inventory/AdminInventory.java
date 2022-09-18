package net.crankedpvp.vouchers.inventory;

import dev.triumphteam.gui.guis.GuiItem;
import dev.triumphteam.gui.guis.PaginatedGui;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.vouchers.VouchersPlugin;
import net.crankedpvp.vouchers.struct.Voucher;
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

    Map<String, Voucher> vouchersMap = VouchersPlugin.getInstance().getVoucherRegister().getVouchers();

    public AdminInventory(Player player) {
        this.adminInventory = new PaginatedGui(6, 36, "Cranked Vouchers");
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
        for (Voucher voucher : this.vouchersMap.values()) {
            ItemStack item = voucher.createVoucherItem(1);
            this.adminInventory.addItem(new GuiItem(item, event -> {
                if(player.hasPermission("vouchers.*")) player.getInventory().addItem(item);
            }));
        }
    }

    private ItemStack createFillerItem() {
        ItemStack item = new ItemStack(Material.STAINED_GLASS_PANE, 1, DyeColor.GRAY.getData());
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(CC.translate("&cCranked&fPvP"));
        item.setItemMeta(meta);
        return item;
    }
}
