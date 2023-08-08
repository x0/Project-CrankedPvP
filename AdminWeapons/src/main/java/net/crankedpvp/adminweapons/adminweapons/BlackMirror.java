package net.crankedpvp.adminweapons.adminweapons;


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

public class BlackMirror extends AdminWeapon implements IVanillaEnchantments, ICustomEnchantments, ICustomItems, IArmorSet, Weighable {

    @Override
    public String getName() {
        return "Black Mirror";
    }

    @Override
    public Material getMaterial() {
        return Material.DIAMOND_AXE;
    }

    @Override
    public String getDisplayName() {
        return CC.translateAlternating("Black Mirror", "&7&l&o", "&8&l&o");
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "",
                "&7&oMirror mirror, on the wall..",
                "&7&oWho's most likely to &c&odie &7&oin this &8&obrawl&7&o?"
        );
    }

    @Override
    public Map<Enchantment, Integer> getVanillaEnchantments() {
        return new HashMap<Enchantment, Integer>() {{
            put(org.bukkit.enchantments.Enchantment.DAMAGE_ALL, 5);
            put(org.bukkit.enchantments.Enchantment.DURABILITY, 3);
        }};
    }

    @Override
    public Map<net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment, Integer> getCustomEnchantments() {
        return new HashMap<net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment, Integer>() {{
            put(EnchantRegister.getInstance().getEnchantmentFromID("barbarian"), 4);
            put(EnchantRegister.getInstance().getEnchantmentFromID("rage"), 6);
            put(EnchantRegister.getInstance().getEnchantmentFromID("devour"), 4);
            put(EnchantRegister.getInstance().getEnchantmentFromID("insanity"), 8);
            put(EnchantRegister.getInstance().getEnchantmentFromID("bleed"), 6);
            put(EnchantRegister.getInstance().getEnchantmentFromID("cleave"), 7);
            put(EnchantRegister.getInstance().getEnchantmentFromID("divineimmolation"), 4);
            put(EnchantRegister.getInstance().getEnchantmentFromID("silence"), 4);
            put(EnchantRegister.getInstance().getEnchantmentFromID("solitude"), 3);
        }};
    }

    @Override
    public boolean equipWhiteScroll() {
        return true;
    }

    @Override
    public boolean equipHolyWhiteScroll() {
        return false;
    }

    @Override
    public int equipWeaponOrb() {
        return 0;
    }

    @Override
    public ArmorSet getArmorSet() {
        return ArmorSetRegister.getInstance().getArmorSetFromID("nightmare");
    }

    @Override
    public int getWeight() {
        return 10;
    }
}