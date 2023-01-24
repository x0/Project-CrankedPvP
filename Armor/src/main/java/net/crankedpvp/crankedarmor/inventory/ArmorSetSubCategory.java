package net.crankedpvp.crankedarmor.inventory;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import net.crankedpvp.crankedarmor.CrankedArmor;
import net.crankedpvp.crankedarmor.struct.*;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.Arrays;

public class ArmorSetSubCategory {
    private final Gui armorSetsInventory;

    public Gui getUI() {
        return this.armorSetsInventory;
    }

    public ArmorSetSubCategory(Player player, String setName) {
        this.armorSetsInventory = new Gui(2, "Armor Set: " + setName);
        this.armorSetsInventory.setDefaultClickAction(event -> event.setCancelled(true));

        this.armorSetsInventory.setItem(8, new GuiItem(createBackButton(), event -> {
            player.closeInventory();
            ArmorSetsInventory armorSetsInventory = new ArmorSetsInventory(player);
            armorSetsInventory.getUI().open(player);
            player.playSound(player.getLocation(), Sound.BAT_TAKEOFF, 2.0F, 2.0F);
        }));


        ArmorSet armorSet = CrankedArmor.getInstance().getArmorSetRegister().getArmorSetFromID(setName);
        armorSet.getSetItemsWithData().forEach(itemStack -> this.armorSetsInventory.addItem(new GuiItem(itemStack, event -> {
            if(player.hasPermission("cranked.admin")) player.getInventory().addItem(event.getCurrentItem());
        })));
        if(armorSet instanceof Weapon) {
            if(armorSet instanceof Sword) this.armorSetsInventory.addItem(new GuiItem(armorSet.tryBuildSword(), event -> {
                if(player.hasPermission("cranked.admin")) player.getInventory().addItem(event.getCurrentItem());
            }));
            if(armorSet instanceof Axe) this.armorSetsInventory.addItem(new GuiItem(armorSet.tryBuildAxe(), event -> {
                if(player.hasPermission("cranked.admin")) player.getInventory().addItem(event.getCurrentItem());
            }));
            if(armorSet instanceof Bow) this.armorSetsInventory.addItem(new GuiItem(armorSet.tryBuildBow(), event -> {
                if(player.hasPermission("cranked.admin")) player.getInventory().addItem(event.getCurrentItem());
            }));

        }
        if(player.hasPermission("cranked.admin")) this.armorSetsInventory.addItem(new GuiItem(collectSetButton(setName), event -> armorSet.getSetItemsWithData().forEach(itemStack -> player.getInventory().addItem(itemStack))));
        if(player.hasPermission("cranked.admin")) this.armorSetsInventory.addItem(new GuiItem(getPlainLootboxButton(setName), event -> armorSet.givePlayerArmorSetLootbox(player, false, false)));
        if(player.hasPermission("cranked.admin")) this.armorSetsInventory.addItem(new GuiItem(getEnchantedLootboxButton(setName), event -> armorSet.givePlayerArmorSetLootbox(player, true, false)));
        if(player.hasPermission("cranked.admin")) this.armorSetsInventory.addItem(new GuiItem(getEnchantedLootboxButtonRandom(setName), event -> armorSet.givePlayerArmorSetLootbox(player, true, true)));
    }

    private ItemStack createBackButton() {
        return new ItemBuilder(Material.ARROW, "&c<-- Go Back").setGlowing().colorize().build();
    }

    private ItemStack collectSetButton(String setName) {
        return new ItemBuilder(Material.REDSTONE_TORCH_ON, "&aCollect Full Armor Set", "&7Click this button to collect the", "&7full " + setName + " armor set").colorize().build();
    }

    private ItemStack getPlainLootboxButton(String setName) {
        return new ItemBuilder(Material.CHEST, "&6Set Lootbox: &fPlain", "&7Click this button to collect the", "&7plain armor lootbox for the " + setName + " armor set").colorize().build();
    }

    private ItemStack getEnchantedLootboxButtonRandom(String setName) {
        return new ItemBuilder(Material.ENDER_CHEST, "&6Set Lootbox: &dEnchanted &7(Random Level Enchants)", "&7Click this button to collect the", "&7enchanted armor lootbox for the " + setName + " armor set").colorize().build();
    }

    private ItemStack getEnchantedLootboxButton(String setName) {
        return new ItemBuilder(Material.ENDER_CHEST, "&6Set Lootbox: &dEnchanted", "&7Click this button to collect the", "&7enchanted armor lootbox for the " + setName + " armor set").colorize().build();
    }
}
