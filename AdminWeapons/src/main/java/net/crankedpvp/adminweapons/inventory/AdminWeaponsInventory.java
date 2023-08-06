package net.crankedpvp.adminweapons.inventory;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import net.crankedpvp.adminweapons.AdminWeaponsPlugin;
import net.crankedpvp.adminweapons.struct.AdminWeapon;
import net.crankedpvp.crankedutils.interfaces.Weighable;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;

public class AdminWeaponsInventory {
    private final Gui adminWeaponsInventory;

    public Gui getUI() {
        return this.adminWeaponsInventory;
    }

    Collection<AdminWeapon> adminWeapons = AdminWeaponsPlugin.getInstance().getAdminWeaponRegister().getAdminWeapons();

    public AdminWeaponsInventory() {
        this.adminWeaponsInventory = new Gui(6, "Cranked Admin Weapons");
        this.adminWeaponsInventory.setDefaultClickAction(event -> event.setCancelled(true));
        this.adminWeaponsInventory.getFiller().fillBorder(new GuiItem(createFillerItem()));
        this.adminWeaponsInventory.updateItem(6, 5, new GuiItem(createExitItem(), event -> event.getWhoClicked().closeInventory()));
        this.adminWeaponsInventory.updateItem(1, 5, new GuiItem(createInformationItem()));

        List<AdminWeapon> adminWeaponList = new ArrayList<>(this.adminWeapons);
        adminWeaponList.sort(Comparator.comparing(adminWeapon -> {
            if(!(adminWeapon instanceof Weighable)) return 0;
            return ((Weighable) adminWeapon).getWeight();
        }));

        for(AdminWeapon adminWeapon : adminWeaponList) {
            if(!(adminWeapon instanceof Weighable)) continue;
            this.adminWeaponsInventory.addItem(new GuiItem(adminWeapon.buildItem(), event -> {
                if(event.getWhoClicked().hasPermission("cranked.admin")) event.getWhoClicked().getInventory().addItem(adminWeapon.buildItem());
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
