package net.crankedpvp.adminweapons.adminweapons.madebyretards;

import net.crankedpvp.adminweapons.struct.AdminWeapon;
import net.crankedpvp.adminweapons.struct.ICustomEnchantments;
import net.crankedpvp.adminweapons.struct.ICustomItems;
import net.crankedpvp.adminweapons.struct.IVanillaEnchantments;
import net.crankedpvp.crankedenchants.struct.EnchantRegister;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedutils.interfaces.Weighable;
import org.bukkit.Material;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Nagamaki extends AdminWeapon implements IVanillaEnchantments, ICustomEnchantments, ICustomItems, Weighable {

    @Override
    public String getName() {
        return "Nagamaki";
    }

    @Override
    public Material getMaterial() {
        return Material.DIAMOND_SWORD;
    }

    @Override
    public String getDisplayName() {
        return "&f&ki&r&6&l❃&f&ki&r &6&lN&e&la&6&lg&e&la&6&lm&e&la&6&lk&e&li &f&ki&r&6&l❃&f&ki&r";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "",
                "&7&oA sword with an exceptionally long handle",
                "&7&ousually about as long as the blade",
                "&7&othe name refers to the length of the handle wrapping...",
                "",
                "&6Abilites:",
                "&6• &f+10% Outgoing Damage to players wielding swords.",
                "&6• &f-5% Incoming Damage from swords",
                "",
                "&6the &e&lNagamaki &6was used as an infantry weapon, frequently used against cavalry",
                "&6use this sword to sweep the battlefield and emerge as the &e&lvictor&6..."

        );
    }

    @Override
    public Map<Enchantment, Integer> getCustomEnchantments() {
        return new HashMap<Enchantment, Integer>() {{
            put(EnchantRegister.getInstance().getEnchantmentFromID("divineimmolation"), 4);
            put(EnchantRegister.getInstance().getEnchantmentFromID("rage"), 6);
            put(EnchantRegister.getInstance().getEnchantmentFromID("silence"), 4);
            put(EnchantRegister.getInstance().getEnchantmentFromID("lifesteal"), 5);
            put(EnchantRegister.getInstance().getEnchantmentFromID("dominate"), 4);
            put(EnchantRegister.getInstance().getEnchantmentFromID("enrage"), 3);
            put(EnchantRegister.getInstance().getEnchantmentFromID("execute"), 7);
            put(EnchantRegister.getInstance().getEnchantmentFromID("solitude"), 3);
            put(EnchantRegister.getInstance().getEnchantmentFromID("paralyze"), 4);
        }};
    }

    @Override
    public Map<org.bukkit.enchantments.Enchantment, Integer> getVanillaEnchantments() {
        return new HashMap<org.bukkit.enchantments.Enchantment, Integer>() {{
            put(org.bukkit.enchantments.Enchantment.DAMAGE_ALL, 5);
            put(org.bukkit.enchantments.Enchantment.DURABILITY, 3);
        }};
    }

    @Override
    public boolean equipWhiteScroll() {
        return true;
    }

    @Override
    public boolean equipHolyWhiteScroll() {
        return false;
    }

    @Override
    public int equipWeaponOrb() {
        return 9;
    }

    @Override
    public int getWeight() {
        return 3;
    }
}