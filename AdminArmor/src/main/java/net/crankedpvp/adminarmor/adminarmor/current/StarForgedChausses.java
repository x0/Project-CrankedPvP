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

public class StarForgedChausses extends AdminArmor implements CustomEnchantments, VanillaEnchantments {
    @Override
    public String getName() {
        return "Star Forged Chausses";
    }

    @Override
    public Material getMaterial() {
        return Material.DIAMOND_LEGGINGS;
    }

    @Override
    public String getDisplayName() {
        return "&6&kii&r &e&lStar Forged Chausses &6&kii&r";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "",
                "&eLeg armor forged from the hearts of dying stars",
                "&ethat grant the wearer the power to manipulate",
                "&egravity and shoot beams of intense &b&l&nENERGY."
        );
    }


    @Override
    public Map<Enchantment, Integer> getCustomEnchantments() {
        EnchantRegister enchantRegister = EnchantRegister.getInstance();
        return new HashMap<Enchantment, Integer>() {{
            put(enchantRegister.getEnchantmentFromID("lucky"), 10);
            put(enchantRegister.getEnchantmentFromID("obsidianshield"), 1);
            put(enchantRegister.getEnchantmentFromID("anticactus"), 1);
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
        //return AdminArmorAPI.getArmorSetFromID("fortune");
        return AdminArmorAPI.getArmorSetFromID("dragon");
    }
}
