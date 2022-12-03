package net.crankedpvp.adminweapons.inventory;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import net.crankedpvp.adminweapons.AdminWeaponsPlugin;
import net.crankedpvp.adminweapons.struct.AdminWeapon;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.Collection;

public class AdminWeaponsInventory {
    private final Gui adminWeaponsInventory;

    public Gui getUI() {
        return this.adminWeaponsInventory;
    }

    Collection<AdminWeapon> adminWeapons = AdminWeaponsPlugin.getInstance().getAdminWeaponRegister().getAdminWeapons();

    public AdminWeaponsInventory(Player player) {
        this.adminWeaponsInventory = new Gui(6, "Cranked Admin Weapons");
        this.adminWeaponsInventory.setDefaultClickAction(event -> event.setCancelled(true));
        this.adminWeaponsInventory.getFiller().fillBorder(new GuiItem(createFillerItem()));
        this.adminWeaponsInventory.updateItem(6, 5, new GuiItem(createExitItem(), event -> player.closeInventory()));
        this.adminWeaponsInventory.updateItem(1, 5, new GuiItem(createInformationItem()));

        for(AdminWeapon adminWeapon : this.adminWeapons) {
            this.adminWeaponsInventory.addItem(new GuiItem(adminWeapon.buildItem(), event -> {
                if(player.hasPermission("cranked.admin")) player.getInventory().addItem(adminWeapon.buildItem());
            }));
        }
    }

    private ItemStack createExitItem() {
        ItemStack item = new ItemStack(Material.BED);
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(CC.translate("&cExit Admin Weapons menu"));
        item.setItemMeta(meta);
        return item;
    }

    private ItemStack createInformationItem() {
        return new ItemBuilder(Material.BOOK, "&a&lCranked Admin Weapons",
                "&7Admin weapons are special weapons",
                "&7hand-crafted by the best warriors.",
                "",
                "&7Each weapon has it's own effects and",
                "&7abilities, and also may have over-leveled",
                "&7enchantments.")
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
