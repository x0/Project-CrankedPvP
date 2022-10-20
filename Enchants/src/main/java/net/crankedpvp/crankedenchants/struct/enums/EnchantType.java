package net.crankedpvp.crankedenchants.struct.enums;

import lombok.Getter;
import net.crankedpvp.crankedenchants.struct.EnchantRegister;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedutils.utils.MiscUtils;
import org.bukkit.Material;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Getter
public enum EnchantType {
    HELMET(Material.DIAMOND_HELMET, true, Material.LEATHER_HELMET, Material.IRON_HELMET, Material.CHAINMAIL_HELMET, Material.GOLD_HELMET, Material.DIAMOND_HELMET),
    CHESTPLATE(Material.DIAMOND_CHESTPLATE, true, Material.LEATHER_CHESTPLATE, Material.IRON_CHESTPLATE, Material.CHAINMAIL_CHESTPLATE, Material.GOLD_CHESTPLATE, Material.DIAMOND_CHESTPLATE),
    LEGGINGS(Material.DIAMOND_LEGGINGS, true, Material.LEATHER_LEGGINGS, Material.IRON_LEGGINGS, Material.CHAINMAIL_LEGGINGS, Material.GOLD_LEGGINGS, Material.DIAMOND_LEGGINGS),
    BOOTS(Material.DIAMOND_BOOTS, true, Material.LEATHER_BOOTS, Material.IRON_BOOTS, Material.CHAINMAIL_BOOTS, Material.GOLD_BOOTS, Material.DIAMOND_BOOTS),
    SWORD(Material.DIAMOND_SWORD, true, Material.WOOD_SWORD, Material.IRON_SWORD, Material.STONE_SWORD, Material.GOLD_SWORD, Material.DIAMOND_SWORD),
    BOW(Material.BOW,true, Material.BOW),
    PICKAXE(Material.DIAMOND_PICKAXE, true, Material.WOOD_PICKAXE, Material.IRON_PICKAXE, Material.STONE_PICKAXE, Material.GOLD_PICKAXE, Material.DIAMOND_PICKAXE),
    SHOVEL(Material.DIAMOND_SPADE, true, Material.WOOD_SPADE, Material.IRON_SPADE, Material.STONE_SPADE, Material.GOLD_SPADE, Material.DIAMOND_SPADE),
    AXE(Material.DIAMOND_AXE, true, Material.WOOD_AXE, Material.IRON_AXE, Material.STONE_AXE, Material.GOLD_AXE, Material.DIAMOND_AXE),
    HOE(Material.DIAMOND_HOE, true, Material.WOOD_HOE, Material.IRON_HOE, Material.STONE_HOE, Material.GOLD_HOE, Material.DIAMOND_HOE),
    TOOL(Material.GOLD_PICKAXE, true, EnchantType.PICKAXE, EnchantType.SHOVEL, EnchantType.AXE, EnchantType.HOE),
    PICKAXE_SHOVEL(Material.IRON_PICKAXE, true, EnchantType.PICKAXE, EnchantType.SHOVEL),
    ARMOR(Material.GOLD_CHESTPLATE, true, EnchantType.HELMET, EnchantType.CHESTPLATE, EnchantType.LEGGINGS, EnchantType.BOOTS),
    BOOTS_AND_HELMET(Material.GOLD_BOOTS, true, EnchantType.BOOTS, EnchantType.HELMET),
    WEAPON(Material.GOLD_SWORD, true, EnchantType.SWORD, EnchantType.AXE),
    WEAPONS_AND_TOOLS(Material.GOLD_AXE, true, EnchantType.WEAPON, EnchantType.TOOL)
    ;



    private final List<Material> items = new ArrayList<>();
    private final Material display;
    private boolean displayInGUI;

    EnchantType(Material display, boolean displayInGUI, Material... itemsStack) {
        items.addAll(Arrays.asList(itemsStack));
        this.display = display;
        this.displayInGUI = displayInGUI;
    }


    EnchantType(Material display, boolean displayInGUI, EnchantType... enchantTypes) {
        for (EnchantType enchantType : enchantTypes) {
            items.addAll(enchantType.getItems());
        }
        this.display = display;
        this.displayInGUI = displayInGUI;
    }

    public List<Material> getItems() {
        return items;
    }

    public String getFormatedName() {
        return MiscUtils.toNiceString(this.name());
    }


}
