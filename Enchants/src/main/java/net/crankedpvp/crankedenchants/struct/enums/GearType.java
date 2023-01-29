package net.crankedpvp.crankedenchants.struct.enums;

import lombok.Getter;
import net.crankedpvp.crankedutils.utils.MiscUtils;
import org.bukkit.Material;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Getter
public enum GearType {

    HELMET(Material.LEATHER_HELMET, Material.IRON_HELMET, Material.CHAINMAIL_HELMET, Material.GOLD_HELMET, Material.DIAMOND_HELMET),
    CHESTPLATE(Material.LEATHER_CHESTPLATE, Material.IRON_CHESTPLATE, Material.CHAINMAIL_CHESTPLATE, Material.GOLD_CHESTPLATE, Material.DIAMOND_CHESTPLATE),
    LEGGINGS(Material.LEATHER_LEGGINGS, Material.IRON_LEGGINGS, Material.CHAINMAIL_LEGGINGS, Material.GOLD_LEGGINGS, Material.DIAMOND_LEGGINGS),
    BOOTS(Material.LEATHER_BOOTS, Material.IRON_BOOTS, Material.CHAINMAIL_BOOTS, Material.GOLD_BOOTS, Material.DIAMOND_BOOTS),
    SWORD(Material.WOOD_SWORD, Material.IRON_SWORD, Material.STONE_SWORD, Material.GOLD_SWORD, Material.DIAMOND_SWORD, Material.DIAMOND_HOE),
    BOW(Material.BOW),
    PICKAXE(Material.WOOD_PICKAXE, Material.IRON_PICKAXE, Material.STONE_PICKAXE, Material.GOLD_PICKAXE, Material.DIAMOND_PICKAXE),
    SHOVEL(Material.WOOD_SPADE, Material.IRON_SPADE, Material.STONE_SPADE, Material.GOLD_SPADE, Material.DIAMOND_SPADE),
    AXE(Material.WOOD_AXE, Material.IRON_AXE, Material.STONE_AXE, Material.GOLD_AXE, Material.DIAMOND_AXE, Material.DIAMOND_HOE),
    HOE(Material.WOOD_HOE, Material.IRON_HOE, Material.STONE_HOE, Material.GOLD_HOE, Material.DIAMOND_HOE),
    TOOL(GearType.PICKAXE, GearType.SHOVEL, GearType.AXE, GearType.HOE),
    PICKAXE_SHOVEL(GearType.PICKAXE, GearType.SHOVEL),
    ARMOR(GearType.HELMET, GearType.CHESTPLATE, GearType.LEGGINGS, GearType.BOOTS),
    HELMET_CHESTPLATE_LEGGINGS(GearType.HELMET, GearType.CHESTPLATE, GearType.LEGGINGS),
    BOOTS_AND_HELMET(GearType.BOOTS, GearType.HELMET),
    WEAPON(GearType.SWORD, GearType.AXE),
    WEAPONS_AND_TOOLS(GearType.WEAPON, GearType.TOOL)
    ;

    @Getter
    private final List<Material> items = new ArrayList<>();

    GearType( Material... itemsStack) {
        this.items.addAll(Arrays.asList(itemsStack));
    }

    GearType(GearType... gearTypes) {
        for (GearType gearType : gearTypes) {
            this.items.addAll(gearType.getItems());
        }
    }

    public boolean contains(Material material) {
        return this.items.contains(material);
    }

    public String getFormatedName() {
        return MiscUtils.toNiceString(this.name());
    }
}
