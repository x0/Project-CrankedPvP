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

public class SnowflakeSlippers extends AdminArmor implements CustomEnchantments, VanillaEnchantments {
    @Override
    public String getName() {
        return "Snowflake Slippers";
    }

    @Override
    public Material getMaterial() {
        return Material.DIAMOND_BOOTS;
    }

    @Override
    public String getDisplayName() {
        return "&f&ki&r&b❆&f&ki&r &b&lSnowflake Slippers &f&ki&r&b❆&f&ki&r";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "",
                "&bFor someone who thinks they are from a",
                "&bmovie, they think they are Elsa..",
                "&bIn reality they are not, but just as powerful."
        );
    }


    @Override
    public Map<Enchantment, Integer> getCustomEnchantments() {
        EnchantRegister enchantRegister = EnchantRegister.getInstance();
        return new HashMap<Enchantment, Integer>() {{
            put(enchantRegister.getEnchantmentFromID("springs"), 2);
            put(enchantRegister.getEnchantmentFromID("rocketescape"), 3);
            put(enchantRegister.getEnchantmentFromID("frozen"), 3);
            put(enchantRegister.getEnchantmentFromID("hardened"), 3);
            put(enchantRegister.getEnchantmentFromID("stormcaller"), 4);
            put(enchantRegister.getEnchantmentFromID("cactus"), 2);
            put(enchantRegister.getEnchantmentFromID("voodoo"), 6);
            put(enchantRegister.getEnchantmentFromID("wither"), 5);
            put(enchantRegister.getEnchantmentFromID("poisoned"), 4);
        }};
    }

    @Override
    public boolean isWhitescrolled() {
        return true;
    }

    @Override
    public boolean isHolyWhitescrolled() {
        return false;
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
        //return AdminArmorAPI.getArmorSetFromID("rover");
        return AdminArmorAPI.getArmorSetFromID("yeti");
    }
}
