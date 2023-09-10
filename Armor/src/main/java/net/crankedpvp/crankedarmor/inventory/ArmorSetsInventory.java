package net.crankedpvp.crankedarmor.inventory;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import net.crankedpvp.crankedarmor.CrankedArmor;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedutils.interfaces.Weighable;
import net.crankedpvp.crankedutils.utils.GuiUtil;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;

public class ArmorSetsInventory {
    private final Gui armorSetsInventory;

    public Gui getUI() {
        return this.armorSetsInventory;
    }

    Collection<ArmorSet> armorSets = CrankedArmor.getInstance().getArmorSetRegister().getArmorSets();
    public ArmorSetsInventory(Player player) {
        this.armorSetsInventory = new Gui(4, "Armor Sets");
        this.armorSetsInventory.setDefaultClickAction(event -> event.setCancelled(true));

        List<ArmorSet> armorSetList = new ArrayList<>(armorSets);
        armorSetList.sort(Comparator.comparing(armorSet -> {
            if(!(armorSet instanceof Weighable)) return 0;
            return ((Weighable) armorSet).getWeight();
        }));
        //armorSetList.removeIf(armorSet -> armorSet instanceof Weighable && ((Weighable)armorSet).getWeight() <= 0);

        this.armorSetsInventory.getFiller().fillTop(GuiUtil.createFillerGuiItem());
        this.armorSetsInventory.getFiller().fillBottom(GuiUtil.createFillerGuiItem());
        this.armorSetsInventory.setItem(1, 5, new GuiItem(getSetHierarchyItem()));
        for(ArmorSet armorSet : armorSetList) {
            this.armorSetsInventory.addItem(new GuiItem(armorSet.getDisplayItem(), event -> {
                player.closeInventory();
                ArmorSetSubCategory armorSetSubCategory = new ArmorSetSubCategory(player, armorSet.getID());
                armorSetSubCategory.getUI().open(player);
                player.playSound(player.getLocation(), Sound.CHEST_OPEN, 2.0F, 2.0F);
            }));
        }
        /*

        if(player.hasPermission("cranked.admin")) {
            addBundleButton(player);
            addPremadeBundleButton(player);
            //addEnchantedRandomSetLootboxSubCategoryButton(player);
        }

         */
    }

    private ItemStack getSetHierarchyItem() {
        return new ItemBuilder(Material.LADDER, "&d&lSets Ladder",
                "&7Below is an ordered list of sets.",
                "&7It shows which sets are the worst, and which",
                "&7are the best. It also shows you each sets",
                "&7abilities and effects.").colorize().build();
    }

    private void addBundleButton(Player player) {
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

    private void addPremadeBundleButton(Player player) {
        ItemBuilder itemBuilder = new ItemBuilder(Material.ENDER_CHEST, "&d&lEnchanted Max Set Lootboxes", "&7Click to view the enchanted max", "&7set lootboxes");
        this.armorSetsInventory.addItem(new GuiItem(itemBuilder.colorize().build(), event -> {
            ArmorItemsSubCategory armorItemsSubCategory = new ArmorItemsSubCategory(player, SubCategoryType.ENCHANTED_MAX);
            armorItemsSubCategory.getUI().open(player);
        }));
    }

}
