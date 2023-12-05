package net.crankedpvp.adminweapons.adminweapons.current;

import net.crankedpvp.adminweapons.struct.AdminWeapon;
import net.crankedpvp.adminweapons.struct.ICustomEnchantments;
import net.crankedpvp.adminweapons.struct.ICustomItems;
import net.crankedpvp.adminweapons.struct.IVanillaEnchantments;
import net.crankedpvp.crankedenchants.struct.EnchantRegister;
import net.crankedpvp.crankedutils.interfaces.Weighable;
import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Kaladanda extends AdminWeapon implements IVanillaEnchantments, ICustomEnchantments, ICustomItems, Weighable {

    @Override
    public String getName() {
        return "Kaladanda";
    }

    @Override
    public Material getMaterial() {
        return Material.DIAMOND_SWORD;
    }

    @Override
    public String getDisplayName() {
        return "&c&l&oK&8&l&oa&c&l&ol&8&l&oa&c&l&od&8&l&oa&c&l&on&8&l&od&c&l&oa";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "",
                "&7&oOnly the &f&ostrongest &7&oplayers wield the",
                "&7&ofamous " + CC.translateAlternating("Kaladanda", "&c&o", "&8&o") + " &7&oas it is known as",
                "&7&oa rare &c&oritualized &7&oweapon used to take",
                "&7&odown &2&omutated &7&obosses and &e&ocorrupt &7&ofactions.",
                ""
        );
    }

    @Override
    public Map<Enchantment, Integer> getVanillaEnchantments() {
        return new HashMap<Enchantment, Integer>() {{
            put(org.bukkit.enchantments.Enchantment.DAMAGE_ALL, 5);
        }};
    }

    @Override
    public Map<net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment, Integer> getCustomEnchantments() {
        return new HashMap<net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment, Integer>() {{
            put(EnchantRegister.getInstance().getEnchantmentFromID("execute"), 7);
            put(EnchantRegister.getInstance().getEnchantmentFromID("paralyze"), 4);
            put(EnchantRegister.getInstance().getEnchantmentFromID("rage"), 6);
            put(EnchantRegister.getInstance().getEnchantmentFromID("doublestrike"), 3);
            put(EnchantRegister.getInstance().getEnchantmentFromID("divineimmolation"), 4);
            put(EnchantRegister.getInstance().getEnchantmentFromID("insomnia"), 7);
            put(EnchantRegister.getInstance().getEnchantmentFromID("lifesteal"), 5);
            put(EnchantRegister.getInstance().getEnchantmentFromID("enrage"), 3);
            put(EnchantRegister.getInstance().getEnchantmentFromID("silence"), 4);
            put(EnchantRegister.getInstance().getEnchantmentFromID("solitude"), 3);
            put(EnchantRegister.getInstance().getEnchantmentFromID("inversion"), 4);
            put(EnchantRegister.getInstance().getEnchantmentFromID("dominate"), 4);
            put(EnchantRegister.getInstance().getEnchantmentFromID("assassin"), 5);
            put(EnchantRegister.getInstance().getEnchantmentFromID("block"), 3);
            put(EnchantRegister.getInstance().getEnchantmentFromID("poison"), 3);
            put(EnchantRegister.getInstance().getEnchantmentFromID("trap"), 3);
            put(EnchantRegister.getInstance().getEnchantmentFromID("paralyze"), 4);
        }};
    }

    @Override
    public boolean equipWhiteScroll() {
        return true;
    }

    @Override
    public boolean equipHolyWhiteScroll() {
        return true;
    }

    @Override
    public int equipWeaponOrb() {
        return 0;
    }

    @Override
    public int getWeight() {
        return 6;
    }
}