package net.crankedpvp.adminweapons.adminweapons.current;

import net.crankedpvp.adminweapons.struct.*;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedarmor.struct.ArmorSetRegister;
import net.crankedpvp.crankedenchants.struct.EnchantRegister;
import net.crankedpvp.crankedutils.interfaces.Weighable;
import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SavageHook extends AdminWeapon implements IVanillaEnchantments, ICustomEnchantments, ICustomItems, IArmorSet, IHeroic, IHook, Weighable {

    @Override
    public String getName() {
        return "SavageHook";
    }

    @Override
    public Material getMaterial() {
        return Material.DIAMOND_HOE;
    }

    @Override
    public String getDisplayName() {
        return CC.translateAlternating("Savage Hook", "&f&l&o", "&c&l&o");
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "",
                CC.translateAlternating("Only the goat can use this weapon", "&f&o", "&c&o"),
                CC.translateAlternating("as it was hand-crafted to be as", "&f&o", "&c&o"),
                CC.translateAlternating("powerful as possible, yet only liftable", "&f&o", "&c&o"),
                CC.translateAlternating("by savage, just like thors hammer...", "&f&o", "&c&o"),
                ""
        );
    }

    @Override
    public Map<Enchantment, Integer> getVanillaEnchantments() {
        return new HashMap<Enchantment, Integer>() {{
            put(org.bukkit.enchantments.Enchantment.DAMAGE_ALL, 10);
            put(org.bukkit.enchantments.Enchantment.DURABILITY, 5);
        }};
    }

    @Override
    public Map<net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment, Integer> getCustomEnchantments() {
        return new HashMap<net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment, Integer>() {{
            put(EnchantRegister.getInstance().getEnchantmentFromID("deepbleed"), 10);
            put(EnchantRegister.getInstance().getEnchantmentFromID("divineimmolation"), 5);
            put(EnchantRegister.getInstance().getEnchantmentFromID("silence"), 5);
            put(EnchantRegister.getInstance().getEnchantmentFromID("solitude"), 5);
            put(EnchantRegister.getInstance().getEnchantmentFromID("rage"), 10);
            put(EnchantRegister.getInstance().getEnchantmentFromID("execute"), 10);
            put(EnchantRegister.getInstance().getEnchantmentFromID("lifesteal"), 5);
            put(EnchantRegister.getInstance().getEnchantmentFromID("insanity"), 10);
            put(EnchantRegister.getInstance().getEnchantmentFromID("devour"), 5);
            put(EnchantRegister.getInstance().getEnchantmentFromID("barbarian"), 5);
            put(EnchantRegister.getInstance().getEnchantmentFromID("inversion"), 5);
            put(EnchantRegister.getInstance().getEnchantmentFromID("shadowassassin"), 5);
            put(EnchantRegister.getInstance().getEnchantmentFromID("enrage"), 5);
            put(EnchantRegister.getInstance().getEnchantmentFromID("doublestrike"), 5);
            put(EnchantRegister.getInstance().getEnchantmentFromID("block"), 5);
            put(EnchantRegister.getInstance().getEnchantmentFromID("dominate"), 5);
            put(EnchantRegister.getInstance().getEnchantmentFromID("paralyze"), 5);
        }};
    }

    @Override
    public boolean equipWhiteScroll() {
        return true;
    }

    @Override
    public boolean equipHolyWhiteScroll() {
        return true;
    }

    @Override
    public int equipWeaponOrb() {
        return 25;
    }

    @Override
    public ArmorSet getArmorSet() {
        return ArmorSetRegister.getInstance().getArmorSetFromID("koth");
    }

    @Override
    public int getWeight() {
        return 99;
    }

}