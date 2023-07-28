package net.crankedpvp.adminweapons.adminweapons.cadia.swords;

import net.crankedpvp.adminweapons.AdminWeaponsAPI;
import net.crankedpvp.adminweapons.struct.*;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedenchants.struct.EnchantRegister;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import org.bukkit.Material;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Amnesia extends AdminWeapon implements IArmorSet, ICustomEnchantments, ICustomItems, IVanillaEnchantments {
    @Override
    public String getName() {
        return "Amnesia";
    }

    @Override
    public Material getMaterial() {
        return Material.DIAMOND_SWORD;
    }

    @Override
    public String getDisplayName() {
        return "&3&l≈&9&lAmnesia&3&l≈";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "",
                "&fA sword that has the ability to &9&l&nMENTALLY",
                "&fattack whoever dares to go against it's",
                "&9&l&nBRUTAL &fconsequences!"
        );
    }

    @Override
    public ArmorSet getArmorSet() {
        return AdminWeaponsAPI.getArmorSetFromID("koth");
    }

    @Override
    public Map<Enchantment, Integer> getCustomEnchantments() {
        EnchantRegister enchantRegister = EnchantRegister.getInstance();
        return new HashMap<Enchantment, Integer>() {{
            put(enchantRegister.getEnchantmentFromID("enrage"), 5);

            put(enchantRegister.getEnchantmentFromID("divineimmolation"), 4);
            put(enchantRegister.getEnchantmentFromID("soultrap"), 3);

            put(enchantRegister.getEnchantmentFromID("silence"), 4);
            put(enchantRegister.getEnchantmentFromID("rage"), 6);
            put(enchantRegister.getEnchantmentFromID("execute"), 5);
            put(enchantRegister.getEnchantmentFromID("crushing"), 5);
            put(enchantRegister.getEnchantmentFromID("insanity"), 8);

            put(enchantRegister.getEnchantmentFromID("doublestrike"), 3);
            put(enchantRegister.getEnchantmentFromID("eradicate"), 3);
            put(enchantRegister.getEnchantmentFromID("purge"), 4);
        }};
    }

    @Override
    public Map<org.bukkit.enchantments.Enchantment, Integer> getVanillaEnchantments() {
        return new HashMap<org.bukkit.enchantments.Enchantment, Integer>() {{
            put(org.bukkit.enchantments.Enchantment.DAMAGE_ALL, 6);
            put(org.bukkit.enchantments.Enchantment.DURABILITY, 3);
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
        return 10;
    }
}
