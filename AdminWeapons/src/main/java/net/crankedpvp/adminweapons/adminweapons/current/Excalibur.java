package net.crankedpvp.adminweapons.adminweapons.current;

import net.crankedpvp.adminweapons.struct.*;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedarmor.struct.ArmorSetRegister;
import net.crankedpvp.crankedenchants.struct.EnchantRegister;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedutils.interfaces.Weighable;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Excalibur extends AdminWeapon implements IArmorSet, IHook, IHeroic, Weighable, ICustomItems, ICustomEnchantments, IVanillaEnchantments {

    @Override
    public String getName() {
        return "Excalibur";
    }

    @Override
    public Material getMaterial() {
        return Material.DIAMOND_HOE;
    }

    @Override
    public String getDisplayName() {
        return "&f&ki&r&4✦&f&ki&r &c&l&oExcalibur &f&ki&r&4✦&f&ki&r";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "",
                "&cThe legendary sword of &4King Arthur",
                "&cIt is attributed with magical powers",
                "&cand associated with the rightful",
                "&csovereignty of &4Britain."
        );
    }

    @Override
    public void onOutgoingDamage(Player attacker, Entity victim, EntityDamageByEntityEvent event) {
    }

    @Override
    public void onIncomingDamage(Player victim, Entity attacker, EntityDamageByEntityEvent event) {
    }

    @Override
    public Map<Enchantment, Integer> getCustomEnchantments() {
        return new HashMap<Enchantment, Integer>() {{
            put(EnchantRegister.getInstance().getEnchantmentFromID("rage"), 7);
            put(EnchantRegister.getInstance().getEnchantmentFromID("insanity"), 8);
            put(EnchantRegister.getInstance().getEnchantmentFromID("divineimmolation"), 4);
            put(EnchantRegister.getInstance().getEnchantmentFromID("shadowassassin"), 3);
            put(EnchantRegister.getInstance().getEnchantmentFromID("deepbleed"), 5);
            put(EnchantRegister.getInstance().getEnchantmentFromID("silence"), 4);
            put(EnchantRegister.getInstance().getEnchantmentFromID("execute"), 7);
            put(EnchantRegister.getInstance().getEnchantmentFromID("enrage"), 3);
        }};
    }

    @Override
    public Map<org.bukkit.enchantments.Enchantment, Integer> getVanillaEnchantments() {
        return new HashMap<org.bukkit.enchantments.Enchantment, Integer>() {{
            put(org.bukkit.enchantments.Enchantment.DAMAGE_ALL, 6);
            put(org.bukkit.enchantments.Enchantment.DURABILITY, 3);
            put(org.bukkit.enchantments.Enchantment.FIRE_ASPECT, 3);
        }};
    }

    @Override
    public ArmorSet getArmorSet() {
        return ArmorSetRegister.getInstance().getArmorSetFromID("draco");
    }

    @Override
    public int getWeight() {
        return 30;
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
        return 12;
    }

}
