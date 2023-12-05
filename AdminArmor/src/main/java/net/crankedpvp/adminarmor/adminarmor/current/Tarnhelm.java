package net.crankedpvp.adminarmor.adminarmor.current;

import net.crankedpvp.adminarmor.AdminArmorAPI;
import net.crankedpvp.adminarmor.struct.AdminArmor;
import net.crankedpvp.adminarmor.struct.CustomEnchantments;
import net.crankedpvp.adminarmor.struct.VanillaEnchantments;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedenchants.struct.EnchantRegister;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import org.bukkit.Material;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Tarnhelm extends AdminArmor implements CustomEnchantments, VanillaEnchantments {
    @Override
    public String getName() {
        return "Tarnhelm";
    }

    @Override
    public Material getMaterial() {
        return Material.DIAMOND_HELMET;
    }

    @Override
    public String getDisplayName() {
        return "&b&l~&9&l-== &b&l&oTarn&3&l&ohelm &9&l==-&b&l~";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList("", "&fA helmet seemingly supplying the wearer", "&fwith somewhat &5magical &fpowers... Equip it!", "&c&oI dare you...");
    }

    @Override
    public Map<Enchantment, Integer> getCustomEnchantments() {
        EnchantRegister enchantRegister = EnchantRegister.getInstance();
        return new HashMap<Enchantment, Integer>() {{
            put(enchantRegister.getEnchantmentFromID("tank"), 4);
            put(enchantRegister.getEnchantmentFromID("implants"), 3);
            put(enchantRegister.getEnchantmentFromID("armored"), 4);
            put(enchantRegister.getEnchantmentFromID("angelic"), 5);
            put(enchantRegister.getEnchantmentFromID("valor"), 5);
            put(enchantRegister.getEnchantmentFromID("deathgod"), 3);
            put(enchantRegister.getEnchantmentFromID("drunk"), 4);
        }};
    }

    @Override
    public boolean isWhitescrolled() {
        return true;
    }

    @Override
    public boolean isHolyWhitescrolled() {
        return true;
    }

    @Override
    public int getArmorOrbLevel() {
        return 0;
    }

    @Override
    public Map<org.bukkit.enchantments.Enchantment, Integer> getVanillaEnchantments() {
        return new HashMap<org.bukkit.enchantments.Enchantment, Integer>() {{
            put(org.bukkit.enchantments.Enchantment.PROTECTION_ENVIRONMENTAL, 5);
            put(org.bukkit.enchantments.Enchantment.DURABILITY, 3);
        }};
    }

    @Override
    public ArmorSet getArmorSet() {
        return AdminArmorAPI.getArmorSetFromID("yijki");
    }
}
