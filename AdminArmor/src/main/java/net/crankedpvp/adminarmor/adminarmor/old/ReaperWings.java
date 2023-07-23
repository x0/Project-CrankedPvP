package net.crankedpvp.adminarmor.adminarmor.old;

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

public class ReaperWings extends AdminArmor implements CustomEnchantments, VanillaEnchantments {
    @Override
    public String getName() {
        return "Reaper Wings";
    }

    @Override
    public Material getMaterial() {
        return Material.DIAMOND_CHESTPLATE;
    }

    @Override
    public String getDisplayName() {
        return "&4✦&c==- &4&lReaper's Wings &c-==&4✦";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList("", "&4Do you dare to &nchallenge&r &4me",
                "&4above the safety of the ground?",
                "");
    }

    @Override
    public Map<Enchantment, Integer> getCustomEnchantments() {
        EnchantRegister enchantRegister = EnchantRegister.getInstance();
        return new HashMap<Enchantment, Integer>() {{
            put(enchantRegister.getEnchantmentFromID("planetarydeathbringer"), 1);
            put(enchantRegister.getEnchantmentFromID("overload"), 3);
            put(enchantRegister.getEnchantmentFromID("armored"), 4);
            put(enchantRegister.getEnchantmentFromID("angelic"), 5);
            put(enchantRegister.getEnchantmentFromID("valor"), 5);
            put(enchantRegister.getEnchantmentFromID("leadership"), 5);
            put(enchantRegister.getEnchantmentFromID("wither"), 5);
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
        return 10;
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
        return AdminArmorAPI.getArmorSetFromID("reaper");
    }
}
