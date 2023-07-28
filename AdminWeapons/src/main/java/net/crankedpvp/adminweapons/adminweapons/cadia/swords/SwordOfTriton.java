package net.crankedpvp.adminweapons.adminweapons.cadia.swords;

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

public class SwordOfTriton extends AdminWeapon implements IArmorSet, ICustomEnchantments, ICustomItems, IVanillaEnchantments {

    @Override
    public String getName() {
        return "Sword Of Triton";
    }

    @Override
    public Material getMaterial() {
        return Material.DIAMOND_SWORD;
    }

    @Override
    public String getDisplayName() {
        return "&b&l\\&nSword of&3&l&n Triton&r&3&l/";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "",
                "&bA &9&lLEGENDARY &bbroadsword that holds a strengthened",
                "&bpower to those that wield it. Widely known to be held",
                "&bby pirates such as &8&lBlackbeard &b& &5&lHector Barbossa&b!"
        );
    }

    @Override
    public ArmorSet getArmorSet() {
        return AdminWeaponsAPI.getArmorSetFromID("pirate");
    }

    @Override
    public Map<net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment, Integer> getCustomEnchantments() {
        EnchantRegister enchantRegister = EnchantRegister.getInstance();
        return new HashMap<net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment, Integer>() {{
            put(enchantRegister.getEnchantmentFromID("divineimmolation"), 4);

            put(enchantRegister.getEnchantmentFromID("rage"), 6);
            put(enchantRegister.getEnchantmentFromID("crushing"), 5);
            put(enchantRegister.getEnchantmentFromID("lifesteal"), 5);
            put(enchantRegister.getEnchantmentFromID("silence"), 4);

            put(enchantRegister.getEnchantmentFromID("petrify"), 5);
            put(enchantRegister.getEnchantmentFromID("purge"), 4);
            put(enchantRegister.getEnchantmentFromID("eradicate"), 3);

            put(enchantRegister.getEnchantmentFromID("iceaspect"), 4);
            put(enchantRegister.getEnchantmentFromID("deathcurse"), 4);
        }};
    }

    @Override
    public Map<Enchantment, Integer> getVanillaEnchantments() {
        return new HashMap<Enchantment, Integer>() {{
            put(Enchantment.DAMAGE_ALL, 5);
            put(Enchantment.DURABILITY, 3);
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
