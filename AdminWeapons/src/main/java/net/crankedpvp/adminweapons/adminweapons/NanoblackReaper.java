package net.crankedpvp.adminweapons.adminweapons;

import net.crankedpvp.adminweapons.struct.AdminWeapon;
import net.crankedpvp.adminweapons.struct.CustomEnchantments;
import net.crankedpvp.adminweapons.struct.VanillaEnchantments;
import net.crankedpvp.crankedenchants.struct.EnchantRegister;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class NanoblackReaper extends AdminWeapon implements VanillaEnchantments, CustomEnchantments {

    @Override
    public String getName() {
        return "Nanoblack Reaper";
    }

    @Override
    public Material getMaterial() {
        return Material.DIAMOND_AXE;
    }

    @Override
    public String getDisplayName() {
        return "&f&ki&r&5✦&f&ki&r &5&lN&d&la&5&ln&d&lo&5&lb&d&ll&5&la&d&lc&5&lk &8&lReaper &f&ki&r&5✦&f&ki&r";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "",
                "&5Abilities:",
                " &f• +7.5% Outgoing rage damage",
                " &f• -3.5% Incoming damage from enemies",
                " &f• +6.5% Holy white scroll negation chance",
                "",
                "&5She smothered them in her &chatred",
                "&5Unleash a &bstorm &5of &dnanoblack &5energy blades",
                "&5A good critique will find a &cflaw&5 in",
                "&5things that you may think are &dperfect"

        );
    }

    @Override
    public void onIncomingDamage(Player victim, Entity attacker, EntityDamageByEntityEvent event) {
        if(attacker instanceof Player) {
            super.getDamageHandler().reduceDamage(3.5, event, this.getName());
        }
    }

    @Override
    public Map<Enchantment, Integer> getCustomEnchantments() {
        return new HashMap<Enchantment, Integer>() {{
            put(EnchantRegister.getInstance().getEnchantmentFromID("rage"), 6);
            put(EnchantRegister.getInstance().getEnchantmentFromID("silence"), 5);
            put(EnchantRegister.getInstance().getEnchantmentFromID("divineimmolation"), 3);
            put(EnchantRegister.getInstance().getEnchantmentFromID("insanity"), 8);
            put(EnchantRegister.getInstance().getEnchantmentFromID("devour"), 4);
            put(EnchantRegister.getInstance().getEnchantmentFromID("antigank"), 4);
            put(EnchantRegister.getInstance().getEnchantmentFromID("barbarian"), 4);
            put(EnchantRegister.getInstance().getEnchantmentFromID("cleave"), 7);
            put(EnchantRegister.getInstance().getEnchantmentFromID("bleed"), 6);
        }};
    }

    @Override
    public Map<org.bukkit.enchantments.Enchantment, Integer> getVanillaEnchantments() {
        return new HashMap<org.bukkit.enchantments.Enchantment, Integer>() {{
            put(org.bukkit.enchantments.Enchantment.DAMAGE_ALL, 6);
            put(org.bukkit.enchantments.Enchantment.DURABILITY, 3);
            put(org.bukkit.enchantments.Enchantment.FIRE_ASPECT, 2);
        }};
    }
}