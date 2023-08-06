package net.crankedpvp.adminweapons.adminweapons.madebyretards;

import net.crankedpvp.adminweapons.struct.AdminWeapon;
import net.crankedpvp.adminweapons.struct.ICustomEnchantments;
import net.crankedpvp.adminweapons.struct.ICustomItems;
import net.crankedpvp.adminweapons.struct.IVanillaEnchantments;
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

public class Yorukaze extends AdminWeapon implements IVanillaEnchantments, ICustomEnchantments, ICustomItems, Weighable {

    @Override
    public String getName() {
        return "Yorukaze";
    }

    @Override
    public Material getMaterial() {
        return Material.DIAMOND_SWORD;
    }

    @Override
    public String getDisplayName() {
        return "&f&ki&r&3❃&f&ki&r &3&l&nY&f&l&no&3&l&nr&f&l&nu&3&l&nk&f&l&na&3&l&nz&f&l&ne&r &f&ki&r&3❃&f&ki&r";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "",
                "&7&oThe ghostly night wind calls...",
                "&7&oImbued in this sword is the ability",
                "&7&oto silence your foes for eternity.",
                "",
                "&3Abilites:",
                " &3• &fDeal +15% damage to enemies",
                " &3• &f+15% Silence Proc Chance",
                " &3• &f+25% Silence Duration",
                "",
                "&3The blade known as Yorukaze is imbued with a",
                "&3nightly wind that sweeps all foes ahead of it.."

        );
    }

    @Override
    public void onOutgoingDamage(Player attacker, Entity victim, EntityDamageByEntityEvent event) {
        if (victim instanceof Player) {
            Player vic = (Player) victim;
            super.getDamageHandler().increaseDamage(15, event, this.getName());
        }
    }

    @Override
    public Map<Enchantment, Integer> getCustomEnchantments() {
        return new HashMap<Enchantment, Integer>() {{
            put(EnchantRegister.getInstance().getEnchantmentFromID("divineimmolation"), 4);
            put(EnchantRegister.getInstance().getEnchantmentFromID("rage"), 6);
            put(EnchantRegister.getInstance().getEnchantmentFromID("barbarian"), 4);
            put(EnchantRegister.getInstance().getEnchantmentFromID("bleed"), 6);
            put(EnchantRegister.getInstance().getEnchantmentFromID("paralyze"), 4);
            put(EnchantRegister.getInstance().getEnchantmentFromID("insomnia"), 7);
        }};
    }

    @Override
    public Map<org.bukkit.enchantments.Enchantment, Integer> getVanillaEnchantments() {
        return new HashMap<org.bukkit.enchantments.Enchantment, Integer>() {{
            put(org.bukkit.enchantments.Enchantment.DAMAGE_ALL, 6);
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
        return 0;
    }

    @Override
    public int getWeight() {
        return 13;
    }
}