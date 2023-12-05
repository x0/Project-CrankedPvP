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

public class CaptainsDreadHelm extends AdminArmor implements CustomEnchantments, VanillaEnchantments {

    @Override
    public String getName() {
        return "Captains Dread Helm";
    }

    @Override
    public Material getMaterial() {
        return Material.DIAMOND_HELMET;
    }

    @Override
    public String getDisplayName() {
        return "&4&kii&r &c&lCaptains Dread Helm &4&kii&r";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "",
                "&cA helmet made from the timbers of a cursed",
                "&cship, granting the wearer the power to",
                "&ccommand the winds and waves."
        );
    }


    @Override
    public Map<Enchantment, Integer> getCustomEnchantments() {
        EnchantRegister enchantRegister = EnchantRegister.getInstance();
        return new HashMap<Enchantment, Integer>() {{
            put(enchantRegister.getEnchantmentFromID("drunk"), 4);
            put(enchantRegister.getEnchantmentFromID("enlighted"), 3);
            put(enchantRegister.getEnchantmentFromID("implants"), 3);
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
        //return AdminArmorAPI.getArmorSetFromID("pirate");
        return AdminArmorAPI.getArmorSetFromID("phantom");
    }
}
