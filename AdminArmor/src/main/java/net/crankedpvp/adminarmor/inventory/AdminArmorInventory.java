package net.crankedpvp.adminarmor.inventory;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import net.crankedpvp.adminarmor.AdminArmorPlugin;
import net.crankedpvp.adminarmor.struct.AdminArmor;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.Collection;

public class AdminArmorInventory {
    private final Gui adminArmorInventory;

    public Gui getUI() {
        return this.adminArmorInventory;
    }

    Collection<AdminArmor> adminArmor = AdminArmorPlugin.getInstance().getAdminArmorRegister().getAdminArmor();

    public AdminArmorInventory(Player player) {
        this.adminArmorInventory = new Gui(6, "Cranked Admin Armor");
        this.adminArmorInventory.setDefaultClickAction(event -> event.setCancelled(true));
        this.adminArmorInventory.getFiller().fillBorder(new GuiItem(createFillerItem()));
        this.adminArmorInventory.updateItem(6, 5, new GuiItem(createExitItem(), event -> player.closeInventory()));
        this.adminArmorInventory.updateItem(1, 5, new GuiItem(createInformationItem()));

        for(AdminArmor adminArmor : this.adminArmor) {
            this.adminArmorInventory.addItem(new GuiItem(adminArmor.buildItem(), event -> {
                if(player.hasPermission("cranked.admin")) player.getInventory().addItem(event.getCurrentItem());
            }));
        }
    }

    private ItemStack createExitItem() {
        ItemStack item = new ItemStack(Material.BED);
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(CC.translate("&cExit Admin Armor menu"));
        item.setItemMeta(meta);
        return item;
    }

    private ItemStack createInformationItem() {
        return new ItemBuilder(Material.BOOK, "&a&lCranked Admin Armor", "")
                .colorize().build();
    }

    private ItemStack createFillerItem() {
        ItemStack item = new ItemStack(Material.STAINED_GLASS_PANE, 1, DyeColor.GRAY.getData());
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName("");
        item.setItemMeta(meta);
        return item;
    }
}
