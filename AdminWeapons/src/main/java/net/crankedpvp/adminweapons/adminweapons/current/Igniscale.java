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

public class Igniscale extends AdminWeapon implements IVanillaEnchantments, ICustomEnchantments, ICustomItems, IArmorSet, Weighable {

    @Override
    public String getName() {
        return "Igniscale";
    }

    @Override
    public Material getMaterial() {
        return Material.DIAMOND_AXE;
    }

    @Override
    public String getDisplayName() {
        return "&8&l~&6&l=&e&l- " + CC.translateAlternating("Igniscale", "&e&l&o", "&6&l&o") + " &e&l-&6&l=&8&l~";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "",
                "&7&oWhat is more important? &a&omoney&7&o, &d&opower&7&o,",
                "&b&oknowledge&7&o, &c&ostrength&7&o, or being by the",
                "&7&oside of an actual &e&odragon&7&o..",
                "",
                "&7&oMaybe you &f&othink &7&othat you are &6&opowerful&7&o.",
                "&7&oBut in &f&oreality &7&oyou are just protected...",
                "&7&oThe &e&odragon &7&ois by your side, but the &4&odevil &7&ois not."
        );
    }

    @Override
    public Map<Enchantment, Integer> getVanillaEnchantments() {
        return new HashMap<Enchantment, Integer>() {{
            put(org.bukkit.enchantments.Enchantment.DAMAGE_ALL, 6);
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
        return true;
    }

    @Override
    public int equipWeaponOrb() {
        return 10;
    }

    @Override
    public ArmorSet getArmorSet() {
        return ArmorSetRegister.getInstance().getArmorSetFromID("dragon");
    }

    @Override
    public int getWeight() {
        return 10;
    }
}