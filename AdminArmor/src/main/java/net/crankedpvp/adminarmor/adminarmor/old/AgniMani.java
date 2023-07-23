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
public class AgniMani extends AdminArmor implements CustomEnchantments, VanillaEnchantments {

    @Override
    public String getName() {
        return "Agni Mani";
    }

    @Override
    public Material getMaterial() {
        return Material.DIAMOND_BOOTS;
    }

    @Override
    public String getDisplayName() {
        return "&8~&3-=&b=[ &3&lA&b&lg&3&ln&b&li &3&l& &b&lM&f&la&b&ln&f&li &b]=&3=-&8~";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList("", "&bDo you not hear me CALLING?", "&bI suggest you answer me, now.", "");
    }

    @Override
    public Map<Enchantment, Integer> getCustomEnchantments() {
        EnchantRegister enchantRegister = EnchantRegister.getInstance();
        return new HashMap<Enchantment, Integer>() {{
            put(enchantRegister.getEnchantmentFromID("tank"), 4);
            put(enchantRegister.getEnchantmentFromID("springs"), 2);
            put(enchantRegister.getEnchantmentFromID("armored"), 4);
            put(enchantRegister.getEnchantmentFromID("angelic"), 5);
            put(enchantRegister.getEnchantmentFromID("valor"), 5);
            put(enchantRegister.getEnchantmentFromID("polymorphicmetaphysical"), 1);
            put(enchantRegister.getEnchantmentFromID("hardened"), 3);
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
        return AdminArmorAPI.getArmorSetFromID("sacred");
    }
}