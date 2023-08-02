package net.crankedpvp.adminarmor.adminarmor;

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

public class HoodOfDarkSouls extends AdminArmor implements CustomEnchantments, VanillaEnchantments {

    @Override
    public String getName() {
        return "Hood Of Dark Souls";
    }

    @Override
    public Material getMaterial() {
        return Material.DIAMOND_HELMET;
    }

    @Override
    public String getDisplayName() {
        return "&f&kii&r &4&l&oHood&r &c&lof &4&l&nDark Souls&r &f&kii&r";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "",
                "&4You start to feel dizzy as Dark Souls",
                "&4play tricks on your mind...,",
                "&4You were told this wouldn't be easy,",
                "&4and now you &l&nSUFFER&r &4the consequences."
        );
    }


    @Override
    public Map<Enchantment, Integer> getCustomEnchantments() {
        EnchantRegister enchantRegister = EnchantRegister.getInstance();
        return new HashMap<Enchantment, Integer>() {{
            put(enchantRegister.getEnchantmentFromID("antilife"), 10);
            put(enchantRegister.getEnchantmentFromID("divineenlighted"), 1);

            put(enchantRegister.getEnchantmentFromID("drunk"), 4);
            put(enchantRegister.getEnchantmentFromID("deathgod"), 3);
            put(enchantRegister.getEnchantmentFromID("armored"), 4);

            put(enchantRegister.getEnchantmentFromID("tank"), 4);
            put(enchantRegister.getEnchantmentFromID("valor"), 5);
            put(enchantRegister.getEnchantmentFromID("angelic"), 5);
            put(enchantRegister.getEnchantmentFromID("implants"), 3);

            put(enchantRegister.getEnchantmentFromID("endershift"), 3);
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
        return 11;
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
        //return AdminArmorAPI.getArmorSetFromID("diablo");
    }
}
