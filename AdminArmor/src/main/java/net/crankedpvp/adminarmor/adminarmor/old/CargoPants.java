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

public class CargoPants extends AdminArmor implements CustomEnchantments, VanillaEnchantments {
    @Override
    public String getName() {
        return "Cargo Pants";
    }

    @Override
    public Material getMaterial() {
        return Material.DIAMOND_LEGGINGS;
    }

    @Override
    public String getDisplayName() {
        return "&2&l~==&a&l--&f&l-&2&lCargo &a&lPants&f&l-&a&l--&2&l==~";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList("", "&aAlthough they seem innocent, what secret", "&apower may these leggings hold?", "");
    }

    @Override
    public Map<Enchantment, Integer> getCustomEnchantments() {
        EnchantRegister enchantRegister = EnchantRegister.getInstance();
        return new HashMap<Enchantment, Integer>() {{
            put(enchantRegister.getEnchantmentFromID("tank"), 4);
            put(enchantRegister.getEnchantmentFromID("divineenlighted"), 1);
            put(enchantRegister.getEnchantmentFromID("armored"), 4);
            put(enchantRegister.getEnchantmentFromID("angelic"), 5);
            put(enchantRegister.getEnchantmentFromID("valor"), 5);
            put(enchantRegister.getEnchantmentFromID("cactus"), 2);
            put(enchantRegister.getEnchantmentFromID("voodoo"), 6);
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
            put(org.bukkit.enchantments.Enchantment.PROTECTION_ENVIRONMENTAL, 6);
            put(org.bukkit.enchantments.Enchantment.DURABILITY, 3);
        }};
    }

    @Override
    public ArmorSet getArmorSet() {
        return AdminArmorAPI.getArmorSetFromID("agares");
    }
}
