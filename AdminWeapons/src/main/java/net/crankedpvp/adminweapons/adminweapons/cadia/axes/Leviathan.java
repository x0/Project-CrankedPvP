package net.crankedpvp.adminweapons.adminweapons.cadia.axes;

import net.crankedpvp.adminweapons.AdminWeaponsAPI;
import net.crankedpvp.adminweapons.struct.*;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedenchants.struct.EnchantRegister;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Leviathan extends AdminWeapon implements IArmorSet, ICustomEnchantments, ICustomItems, IVanillaEnchantments {
    @Override
    public String getName() {
        return "Leviathan";
    }

    @Override
    public Material getMaterial() {
        return Material.DIAMOND_AXE;
    }

    @Override
    public String getDisplayName() {
        return "&f&ki&r&3&l&nL&b&l&ne&3&l&nv&b&l&ni&3&l&na&b&l&nt&3&l&nh&b&l&na&3&l&nn&f&ki&r";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "",
                "&bThe two-handed war axe used by &9&l&nGODS&r",
                "&bof &9&l&nWAR&r &bruling all warriors!"
        );
    }

    @Override
    public ArmorSet getArmorSet() {
        return AdminWeaponsAPI.getArmorSetFromID("leviathan");
    }

    @Override
    public Map<net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment, Integer> getCustomEnchantments() {
        EnchantRegister enchantRegister = EnchantRegister.getInstance();
        return new HashMap<net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment, Integer>() {{
            put(enchantRegister.getEnchantmentFromID("internal"), 6);

            put(enchantRegister.getEnchantmentFromID("crushing"), 5);
            put(enchantRegister.getEnchantmentFromID("execute"), 5);
            put(enchantRegister.getEnchantmentFromID("insanity"), 8);
            put(enchantRegister.getEnchantmentFromID("rage"), 6);
            put(enchantRegister.getEnchantmentFromID("silence"), 4);

            put(enchantRegister.getEnchantmentFromID("dualwield"), 3);
            put(enchantRegister.getEnchantmentFromID("eradicate"), 3);
            put(enchantRegister.getEnchantmentFromID("petrify"), 6);
            put(enchantRegister.getEnchantmentFromID("purge"), 6);

            put(enchantRegister.getEnchantmentFromID("deathcurse"), 4);
        }};
    }

    @Override
    public Map<Enchantment, Integer> getVanillaEnchantments() {
        return new HashMap<Enchantment, Integer>() {{
            put(Enchantment.DAMAGE_ALL, 6);
            put(Enchantment.DURABILITY, 10);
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
        return 11;
    }
}
