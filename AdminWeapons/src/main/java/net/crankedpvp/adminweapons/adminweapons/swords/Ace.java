package net.crankedpvp.adminweapons.adminweapons.swords;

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

public class Ace extends AdminWeapon implements IArmorSet, IVanillaEnchantments, ICustomEnchantments, ICustomItems {
    @Override
    public String getName() {
        return "Ace";
    }

    @Override
    public Material getMaterial() {
        return Material.DIAMOND_SWORD;
    }

    @Override
    public String getDisplayName() {
        return "&f&l~&b&lAce&f&l~";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "",
                "&bA mythic &f&l&nROVER &bblade that uses the power",
                "&bof dark lightning energy in bursts that is",
                "&bthat is feared by the most &f&l&nDEADLIEST &bof pirates!"
        );
    }

    @Override
    public ArmorSet getArmorSet() {
        return AdminWeaponsAPI.getArmorSetFromID("rover");
    }

    @Override
    public Map<net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment, Integer> getCustomEnchantments() {
        EnchantRegister enchantRegister = EnchantRegister.getInstance();
        return new HashMap<net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment, Integer>() {{
            put(enchantRegister.getEnchantmentFromID("divineimmolation"), 4);
            put(enchantRegister.getEnchantmentFromID("lockdown"), 4);

            put(enchantRegister.getEnchantmentFromID("crushing"), 5);
            put(enchantRegister.getEnchantmentFromID("execute"), 5);
            put(enchantRegister.getEnchantmentFromID("lifesteal"), 6);
            put(enchantRegister.getEnchantmentFromID("rage"), 6);
            put(enchantRegister.getEnchantmentFromID("silence"), 4);

            put(enchantRegister.getEnchantmentFromID("doublestrike"), 3);
            put(enchantRegister.getEnchantmentFromID("eradicate"), 3);
            put(enchantRegister.getEnchantmentFromID("purge"), 6);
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
