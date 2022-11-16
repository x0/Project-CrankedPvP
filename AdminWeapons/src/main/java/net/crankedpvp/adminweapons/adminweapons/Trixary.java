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
import org.bukkit.inventory.ItemStack;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Trixary extends AdminWeapon implements CustomEnchantments, VanillaEnchantments {

    @Override
    public String getName() {
        return "Trixary";
    }

    @Override
    public Material getMaterial() {
        return Material.DIAMOND_AXE;
    }

    @Override
    public String getDisplayName() {
        return "&f&ki&r&d✦&f&ki&r &5&lT&d&lr&5&li&d&lx&5&la&d&lr&5&ly &f&ki&r&d✦&f&ki&r";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "",
                "&5Abilities:",
                " &f• +10% Outgoing damage while submerged in water",
                " &f• +5% Outgoing Damage to players wielding swords",
                "",
                "&5The trixary has &nsurfaced&r &5again..",
                "&5It's power runs deep through your blood",
                "&5as you are struck by it's glazing edge."
        );
    }

    @Override
    public void onOutgoingDamage(Player attacker, Entity victim, EntityDamageByEntityEvent event) {
        if (victim instanceof Player) {
            if(attacker.getLocation().getBlock().isLiquid())
                super.getDamageHandler().increaseDamage(10, event, this.getName() + " Water");
            Player victimPlayer = (Player)victim;
            ItemStack itemStack = victimPlayer.getItemInHand();
            if(itemStack == null) return;
            if(!itemStack.getType().name().endsWith("_SWORD")) return;
            super.getDamageHandler().increaseDamage(5, event, this.getName() + " Sword");
        }
    }


    @Override
    public Map<Enchantment, Integer> getCustomEnchantments() {
        return new HashMap<Enchantment, Integer>() {{
            put(EnchantRegister.getInstance().getEnchantmentFromID("rage"), 6);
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
            put(org.bukkit.enchantments.Enchantment.DAMAGE_ALL, 5);
            put(org.bukkit.enchantments.Enchantment.DURABILITY, 3);
        }};
    }
}
