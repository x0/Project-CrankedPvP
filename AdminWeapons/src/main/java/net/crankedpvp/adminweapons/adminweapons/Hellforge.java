package net.crankedpvp.adminweapons.adminweapons;

import net.crankedpvp.adminweapons.struct.AdminWeapon;
import net.crankedpvp.adminweapons.struct.ICustomEnchantments;
import net.crankedpvp.adminweapons.struct.IVanillaEnchantments;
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

public class Hellforge extends AdminWeapon implements IVanillaEnchantments, ICustomEnchantments {

    @Override
    public String getName() {
        return "Hellforge";
    }

    @Override
    public Material getMaterial() {
        return Material.DIAMOND_AXE;
    }

    @Override
    public String getDisplayName() {
        return "&f&ki&r&4✦&f&ki&r &4&lH&c&lE&4&lL&c&lL&4&lF&c&lO&4&lR&c&lG&4&lE &f&ki&r&4✦&f&ki&r";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "",
                "&4Abilities:",
                " &f• +10% Outgoing damage while submerged in lava",
                " &f• +15% Chance to negate enemy holy white scrolls",
                " &f• Hellforge Erupt Ability",
                "",
                "&4The power of this axe deteriorates all",
                "&4of those around it. It's power is immense.",
                "&4It cannot, and will not, be stopped."
        );
    }

    @Override
    public void onOutgoingDamage(Player attacker, Entity victim, EntityDamageByEntityEvent event) {
        if (victim instanceof Player) {
            if(attacker.getLocation().getBlock().isLiquid())
                super.getDamageHandler().increaseDamage(10, event, this.getName() + " Lava");
        }
    }

    @Override
    public Map<Enchantment, Integer> getCustomEnchantments() {
        return new HashMap<Enchantment, Integer>() {{
                put(EnchantRegister.getInstance().getEnchantmentFromID("rage"), 7);
                put(EnchantRegister.getInstance().getEnchantmentFromID("antigank"), 4);
                put(EnchantRegister.getInstance().getEnchantmentFromID("devour"), 4);
                put(EnchantRegister.getInstance().getEnchantmentFromID("insanity"), 8);
                put(EnchantRegister.getInstance().getEnchantmentFromID("barbarian"), 4);
                put(EnchantRegister.getInstance().getEnchantmentFromID("silence"), 4);
                put(EnchantRegister.getInstance().getEnchantmentFromID("bleed"), 6);
                put(EnchantRegister.getInstance().getEnchantmentFromID("cleave"), 7);
                put(EnchantRegister.getInstance().getEnchantmentFromID("solitude"), 3);
            }};
    }

    @Override
    public Map<org.bukkit.enchantments.Enchantment, Integer> getVanillaEnchantments() {
        return new HashMap<org.bukkit.enchantments.Enchantment, Integer>() {{
            put(org.bukkit.enchantments.Enchantment.DAMAGE_ALL, 6);
            put(org.bukkit.enchantments.Enchantment.DURABILITY, 3);
        }};
    }
}
