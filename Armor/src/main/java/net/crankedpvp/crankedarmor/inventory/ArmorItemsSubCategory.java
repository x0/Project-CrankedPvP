package net.crankedpvp.crankedarmor.inventory;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import net.crankedpvp.crankedarmor.CrankedArmor;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class ArmorItemsSubCategory {
    private final Gui armorItemsSubCategory;

    public Gui getUI() {
        return this.armorItemsSubCategory;
    }

    public ArmorItemsSubCategory(Player player, SubCategoryType subCategoryType) {
        this.armorItemsSubCategory = new Gui(2, "Armor Items");
        this.armorItemsSubCategory.setDefaultClickAction(event -> event.setCancelled(true));

        this.armorItemsSubCategory.setItem(8, new GuiItem(createBackButton(), event -> {
            player.closeInventory();
            ArmorSetsInventory armorSetsInventory = new ArmorSetsInventory(player);
            armorSetsInventory.getUI().open(player);
            player.playSound(player.getLocation(), Sound.BAT_TAKEOFF, 2.0F, 2.0F);
        }));


        for(ArmorSet armorSet : CrankedArmor.getInstance().getArmorSetRegister().getArmorSets()) {
            ItemBuilder itemBuilder = new ItemBuilder(subCategoryType.getMaterial(), subCategoryType.getName().replace("%set%", armorSet.getDisplayName()));
            this.armorItemsSubCategory.addItem(new GuiItem(itemBuilder.colorizeName().build(), event -> {
                if(player.hasPermission("cranked.admin")) runEvent(armorSet, player, subCategoryType);
            }));
        }
    }

    private void runEvent(ArmorSet armorSet, Player player, SubCategoryType subCategoryType) {
        player.playSound(player.getLocation(), Sound.CHICKEN_EGG_POP, 2.0F, 2.0F);
        switch(subCategoryType) {
            case PLAIN:
                armorSet.givePlayerArmorSetLootbox(player, false, false);
                break;
            case ENCHANTED_MAX:
                armorSet.givePlayerArmorSetLootbox(player, true, false);
                break;
            case ENCHANTED_RANDOM:
                armorSet.givePlayerArmorSetLootbox(player, true, true);
                break;
        }
    }

    private ItemStack createBackButton() {
        return new ItemBuilder(Material.ARROW, "&c<-- Go Back").setGlowing().colorize().build();
    }
}
