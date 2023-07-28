package net.crankedpvp.adminweapons.adminweapons.cadia.axes;

import net.crankedpvp.adminweapons.AdminWeaponsAPI;
import net.crankedpvp.adminweapons.struct.*;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedenchants.struct.EnchantRegister;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import org.bukkit.Material;

import java.util.*;

public class PeaceKeeper extends AdminWeapon implements IArmorSet, ICustomEnchantments, ICustomItems, IVanillaEnchantments {
    @Override
    public String getName() {
        return "Peace Keeper";
    }

    @Override
    public Material getMaterial() {
        return Material.DIAMOND_AXE;
    }

    @Override
    public String getDisplayName() {
        return "&f&ki&d&l&nPEACE&r&f&l☯&5&l&nKEEPER&f&ki&r";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "",
                "&dThe duty of the wielder of this axe is",
                "&dto maintain &5&l&nPEACE&r &dand &5&l&nBALANCE&r &dall",
                "&dacross the seas!"
        );
    }

    @Override
    public ArmorSet getArmorSet() {
        return AdminWeaponsAPI.getArmorSetFromID("orc");
    }

    @Override
    public Map<Enchantment, Integer> getCustomEnchantments() {
        EnchantRegister enchantRegister = EnchantRegister.getInstance();
        return new HashMap<Enchantment, Integer>() {{
            put(enchantRegister.getEnchantmentFromID("internal"), 6);

            put(enchantRegister.getEnchantmentFromID("crushing"), 5);
            put(enchantRegister.getEnchantmentFromID("execute"), 5);
            put(enchantRegister.getEnchantmentFromID("rage"), 6);
            put(enchantRegister.getEnchantmentFromID("silence"), 4);
            put(enchantRegister.getEnchantmentFromID("lifesteal"), 5);

            put(enchantRegister.getEnchantmentFromID("dualwield"), 3);
            put(enchantRegister.getEnchantmentFromID("eradicate"), 3);
            put(enchantRegister.getEnchantmentFromID("doublestrike"), 3);

            put(enchantRegister.getEnchantmentFromID("bleed"), 7);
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