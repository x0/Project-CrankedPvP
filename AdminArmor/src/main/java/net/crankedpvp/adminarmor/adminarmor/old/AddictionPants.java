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

public class AddictionPants extends AdminArmor implements CustomEnchantments, VanillaEnchantments {
    @Override
    public String getName() {
        return "Addiction Pants";
    }

    @Override
    public Material getMaterial() {
        return Material.DIAMOND_LEGGINGS;
    }

    @Override
    public String getDisplayName() {
        return "&f&l<=&5&l~==&d&l--&f&l-&d&lA&5&ld&d&ld&5&li&d&lc&5&lt&d&li&5&lo&d&ln &5&lP&d&la&5&ln&d&lt&5&ls&f&l-&d&l--&5&l==~&f&l=>";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList("", "&dAn addicted gambler will only dig", "&dthemselves a deeper grave the more", "&dthat they gamble...");
    }

    @Override
    public Map<Enchantment, Integer> getCustomEnchantments() {
        EnchantRegister enchantRegister = EnchantRegister.getInstance();
        return new HashMap<Enchantment, Integer>() {{
            put(enchantRegister.getEnchantmentFromID("divineenlighted"), 3);
            put(enchantRegister.getEnchantmentFromID("tank"), 4);
            put(enchantRegister.getEnchantmentFromID("anticactus"), 2);
            put(enchantRegister.getEnchantmentFromID("voodoo"), 6);
            put(enchantRegister.getEnchantmentFromID("obsidianshield"), 1);
            put(enchantRegister.getEnchantmentFromID("armored"), 4);
            put(enchantRegister.getEnchantmentFromID("valor"), 5);
            put(enchantRegister.getEnchantmentFromID("angelic"), 5);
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
        return 12;
    }

    @Override
    public Map<org.bukkit.enchantments.Enchantment, Integer> getVanillaEnchantments() {
        return new HashMap<org.bukkit.enchantments.Enchantment, Integer>() {{
            put(org.bukkit.enchantments.Enchantment.PROTECTION_ENVIRONMENTAL, 5);
            put(org.bukkit.enchantments.Enchantment.PROTECTION_FALL, 5);
            put(org.bukkit.enchantments.Enchantment.PROTECTION_EXPLOSIONS, 5);
            put(org.bukkit.enchantments.Enchantment.DURABILITY, 3);
        }};
    }

    @Override
    public ArmorSet getArmorSet() {
        return AdminArmorAPI.getArmorSetFromID("gambler");
    }
}