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

public class DevilsHeart extends AdminArmor implements CustomEnchantments, VanillaEnchantments {

    @Override
    public String getName() {
        return "The Devils Heart";
    }

    @Override
    public Material getMaterial() {
        return Material.DIAMOND_CHESTPLATE;
    }

    @Override
    public String getDisplayName() {
        return "&f&l<&c&l❤ &4&lThe Devil's Heart &c&l❤&f&l>";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "",
                "&cA legendary object of unsurpassed power and mystery.",
                "&cAn isolated archaeological outpost has suddenly",
                "&cstopped responding to repeated requests for information"

        );
    }


    @Override
    public Map<Enchantment, Integer> getCustomEnchantments() {
        EnchantRegister enchantRegister = EnchantRegister.getInstance();
        return new HashMap<Enchantment, Integer>() {{
            put(enchantRegister.getEnchantmentFromID("fat"), 6);
            //put(enchantRegister.getEnchantmentFromID("mirror"), 5);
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
        return AdminArmorAPI.getArmorSetFromID("draco");
    }
}
