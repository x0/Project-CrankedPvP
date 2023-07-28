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

public class TotsukaBlade extends AdminWeapon implements IArmorSet, ICustomEnchantments, ICustomItems, IVanillaEnchantments {

    @Override
    public String getName() {
        return "Totsuka Blade";
    }

    @Override
    public Material getMaterial() {
        return Material.DIAMOND_SWORD;
    }

    @Override
    public String getDisplayName() {
        return "&d&l&n\\Totsuka &5&l&nBlade/";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "",
                "&dFinally unveiled, the &5&l&nSACRED &d&l&nSWORD, &dsaid to",
                "&dhave &5&l&nSEALED &dthose who tried to oppose",
                "&dit's superior powers of &5&l&nENTRAPMENT!"
        );
    }

    @Override
    public ArmorSet getArmorSet() {
        return AdminWeaponsAPI.getArmorSetFromID("wraith");
    }

    @Override
    public Map<net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment, Integer> getCustomEnchantments() {
        EnchantRegister enchantRegister = EnchantRegister.getInstance();
        return new HashMap<net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment, Integer>() {{
            put(enchantRegister.getEnchantmentFromID("halloweenify"), 4);
            put(enchantRegister.getEnchantmentFromID("enforcer"), 5);

            put(enchantRegister.getEnchantmentFromID("divineimmolation"), 4);

            put(enchantRegister.getEnchantmentFromID("crushing"), 5);
            put(enchantRegister.getEnchantmentFromID("lifesteal"), 5);
            put(enchantRegister.getEnchantmentFromID("rage"), 6);
            put(enchantRegister.getEnchantmentFromID("silence"), 4);
            put(enchantRegister.getEnchantmentFromID("trickshot"), 6);

            put(enchantRegister.getEnchantmentFromID("eradicate"), 3);
            put(enchantRegister.getEnchantmentFromID("purge"), 4);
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
