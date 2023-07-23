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

public class TuxedoClad extends AdminArmor implements CustomEnchantments, VanillaEnchantments {
    @Override
    public String getName() {
        return "Tuxedo Clad";
    }

    @Override
    public Material getMaterial() {
        return Material.DIAMOND_CHESTPLATE;
    }

    @Override
    public String getDisplayName() {
        return "&8~=&c=-&4- &c&lTuxedo Clad &4-&c-=&8=~";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList("", "&cKnowledge is stronger than memory.." , "&cand we should not trust the weaker...", "");
    }

    @Override
    public Map<Enchantment, Integer> getCustomEnchantments() {
        EnchantRegister enchantRegister = EnchantRegister.getInstance();
        return new HashMap<Enchantment, Integer>() {{
            put(enchantRegister.getEnchantmentFromID("planetarydeathbringer"), 2);
            put(enchantRegister.getEnchantmentFromID("godlyoverload"), 1);
            put(enchantRegister.getEnchantmentFromID("valor"), 5);
            put(enchantRegister.getEnchantmentFromID("angelic"), 5);
            put(enchantRegister.getEnchantmentFromID("armored"), 4);
            put(enchantRegister.getEnchantmentFromID("tank"), 4);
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
            put(org.bukkit.enchantments.Enchantment.DURABILITY, 3);
        }};
    }

    @Override
    public ArmorSet getArmorSet() {
        return AdminArmorAPI.getArmorSetFromID("draco");
    }
}