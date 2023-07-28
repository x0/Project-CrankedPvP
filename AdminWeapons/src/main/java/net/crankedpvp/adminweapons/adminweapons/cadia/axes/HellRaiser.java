package net.crankedpvp.adminweapons.adminweapons.cadia.axes;

import net.crankedpvp.adminweapons.AdminWeaponsAPI;
import net.crankedpvp.adminweapons.struct.*;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedenchants.struct.EnchantRegister;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import org.bukkit.Material;

import java.util.*;

public class HellRaiser extends AdminWeapon implements IArmorSet, ICustomEnchantments, ICustomItems, IVanillaEnchantments {
    @Override
    public String getName() {
        return "Hell Raiser";
    }

    @Override
    public Material getMaterial() {
        return Material.DIAMOND_AXE;
    }

    @Override
    public String getDisplayName() {
        return "&f&ki&c&l&nHELL&r&f&l☢&4&l&nRAISER&f&ki&r";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "",
                "&cThose who wield this &4&l&nDEMONIC&r &caxe that",
                "&cwas once help by the &4&l&nKING&r &cof hell,",
                "&cbecome powered with &4&l&nFURY&r&c!"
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
            put(enchantRegister.getEnchantmentFromID("internal"), 6);
            put(enchantRegister.getEnchantmentFromID("enrage"), 5);
            put(enchantRegister.getEnchantmentFromID("enforcer"), 5);


            put(enchantRegister.getEnchantmentFromID("crushing"), 5);
            put(enchantRegister.getEnchantmentFromID("execute"), 5);
            put(enchantRegister.getEnchantmentFromID("insanity"), 8);
            put(enchantRegister.getEnchantmentFromID("rage"), 6);
            put(enchantRegister.getEnchantmentFromID("silence"), 4);

            put(enchantRegister.getEnchantmentFromID("dualwield"), 3);
            put(enchantRegister.getEnchantmentFromID("eradicate"), 3);
        }};
    }

    @Override
    public Map<org.bukkit.enchantments.Enchantment, Integer> getVanillaEnchantments() {
        return new HashMap<org.bukkit.enchantments.Enchantment, Integer>() {{
            put(org.bukkit.enchantments.Enchantment.DAMAGE_ALL, 5);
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