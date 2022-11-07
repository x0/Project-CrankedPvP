package net.crankedpvp.crankedarmor.inventory;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import net.crankedpvp.crankedarmor.CrankedArmor;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;

import java.util.Collection;

public class ArmorSetsInventory {
    private final Gui armorSetsInventory;

    public Gui getUI() {
        return this.armorSetsInventory;
    }

    Collection<ArmorSet> armorSets = CrankedArmor.getInstance().getArmorSetRegister().getArmorSets();

    public ArmorSetsInventory(Player player) {
        this.armorSetsInventory = new Gui(2, "Armor Sets");
        this.armorSetsInventory.setDefaultClickAction(event -> event.setCancelled(true));

        for(ArmorSet armorSet : armorSets) {
            this.armorSetsInventory.addItem(new GuiItem(armorSet.getDisplayItem(), event -> {
                player.closeInventory();
                ArmorSetSubCategory armorSetSubCategory = new ArmorSetSubCategory(player, armorSet.getID());
                armorSetSubCategory.getUI().open(player);
                player.playSound(player.getLocation(), Sound.CHEST_OPEN, 2.0F, 2.0F);
            }));
        }

        if(player.hasPermission("cranked.admin")) {
            addRegularSetLootboxSubCategoryButton(player);
            addEnchantedMaxSetLootboxSubCategoryButton(player);
            addEnchantedRandomSetLootboxSubCategoryButton(player);
        }
    }

    private void addRegularSetLootboxSubCategoryButton(Player player) {
        ItemBuilder itemBuilder = new ItemBuilder(Material.CHEST, "&f&lPlain Set Lootboxes", "&7Click to view the plain set", "&7lootboxes");
        this.armorSetsInventory.addItem(new GuiItem(itemBuilder.colorize().build(), event -> {
            ArmorItemsSubCategory armorItemsSubCategory = new ArmorItemsSubCategory(player, SubCategoryType.PLAIN);
            armorItemsSubCategory.getUI().open(player);
        }));
    }


    private void addEnchantedRandomSetLootboxSubCategoryButton(Player player) {
        ItemBuilder itemBuilder = new ItemBuilder(Material.ENDER_CHEST, "&d&lEnchanted Random Set Lootboxes", "&7Click to view the enchanted random", "&7set lootboxes");
        this.armorSetsInventory.addItem(new GuiItem(itemBuilder.colorize().build(), event -> {
            ArmorItemsSubCategory armorItemsSubCategory = new ArmorItemsSubCategory(player, SubCategoryType.ENCHANTED_RANDOM);
            armorItemsSubCategory.getUI().open(player);
        }));
    }

    private void addEnchantedMaxSetLootboxSubCategoryButton(Player player) {
        ItemBuilder itemBuilder = new ItemBuilder(Material.ENDER_CHEST, "&d&lEnchanted Max Set Lootboxes", "&7Click to view the enchanted max", "&7set lootboxes");
        this.armorSetsInventory.addItem(new GuiItem(itemBuilder.colorize().build(), event -> {
            ArmorItemsSubCategory armorItemsSubCategory = new ArmorItemsSubCategory(player, SubCategoryType.ENCHANTED_MAX);
            armorItemsSubCategory.getUI().open(player);
        }));
    }

}
