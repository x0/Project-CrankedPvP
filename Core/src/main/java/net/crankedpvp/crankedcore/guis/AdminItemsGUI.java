package net.crankedpvp.crankedcore.guis;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import lombok.Getter;
import net.crankedpvp.adminarmor.inventory.AdminArmorInventory;
import net.crankedpvp.adminweapons.inventory.AdminWeaponsInventory;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.staritems.StarItemsAPI;
import net.crankedpvp.staritems.inventory.StarItemsInventory;
import org.bukkit.Material;
import org.bukkit.entity.Player;

public class AdminItemsGUI {

    @Getter
    private final Gui adminItemGUI;

    private final Player player;

    public AdminItemsGUI(Player player) {
        this.player = player;
        this.adminItemGUI = new Gui(1, "Admin Items");
        this.adminItemGUI.setDefaultClickAction(event -> event.setCancelled(true));

        this.addAdminArmorToGUI();
        this.addAdminWeaponsToGUI();
        this.addStarItemsToGUI();
    }

    public void addAdminArmorToGUI() {
        ItemBuilder itemBuilder = new ItemBuilder(Material.DIAMOND_CHESTPLATE, "&c&lAdmin Armor",
                "&7Click to view all admin armor",
                "&7currently unvaulted on the server");
        this.adminItemGUI.addItem(new GuiItem(itemBuilder.setGlowing().colorize().build(), event -> {
            this.player.closeInventory();
            AdminArmorInventory adminArmorInventory = new AdminArmorInventory();
            adminArmorInventory.getUI().open(this.player);
        }));
    }

    public void addAdminWeaponsToGUI() {
        ItemBuilder itemBuilder = new ItemBuilder(Material.GOLD_SWORD, "&6&lAdmin Weapons",
                "&7Click to view all admin weapons",
                "&7currently unvaulted on the server");
        this.adminItemGUI.addItem(new GuiItem(itemBuilder.setGlowing().colorize().build(), event -> {
            this.player.closeInventory();
            AdminWeaponsInventory adminWeaponsInventory = new AdminWeaponsInventory();
            adminWeaponsInventory.getUI().open(this.player);
        }));
    }

    public void addStarItemsToGUI() {
        ItemBuilder itemBuilder = new ItemBuilder(Material.NETHER_STAR, "&d&lStar Items",
                "&7Click to view all star items",
                "&7currently unvaulted on the server");
        this.adminItemGUI.addItem(new GuiItem(itemBuilder.setGlowing().colorize().build(), event -> {
            this.player.closeInventory();
            StarItemsInventory starItemsInventory = StarItemsAPI.getStarItemsUI();
            starItemsInventory.getUI().open(this.player);
        }));
    }
}
