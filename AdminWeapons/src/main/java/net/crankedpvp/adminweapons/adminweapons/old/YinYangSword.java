package net.crankedpvp.adminweapons.adminweapons.old;

import net.crankedpvp.adminweapons.struct.AdminWeapon;
import net.crankedpvp.adminweapons.struct.ICustomEnchantments;
import net.crankedpvp.adminweapons.struct.IVanillaEnchantments;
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

public class YinYangSword extends AdminWeapon implements ICustomEnchantments, IVanillaEnchantments {

    @Override
    public String getName() {
        return "Yin Yang Sword";
    }

    @Override
    public Material getMaterial() {
        return Material.DIAMOND_SWORD;
    }

    @Override
    public String getDisplayName() {
        return "&f&ki&r&5✦&f&ki&r &d&lY&5&li&d&ln &f&l& &5&lY&d&la&5&ln&d&lg &f&ki&r&5✦&f&ki&r";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "",
                "&5Abilities:",
                " &f• +6% Outgoing damage to enemy players",
                " &f• -9% Incoming damage from players wielding axes",
                " &f• Yin & Yang Mark Ability",
                "",
                "&dTwo halves that together &5complete &dwholeness",
                "&dAs both sides chase eachother.. attemping to balance",
                "&dand fix the equilibrium of life.",
                "&dBlessings.. &5Taijitu"

        );
    }

    @Override
    public void onOutgoingDamage(Player attacker, Entity victim, EntityDamageByEntityEvent event) {
        if (victim instanceof Player) {
            super.getDamageHandler().increaseDamage(6, event, this.getName());
        }
    }

    @Override
    public void onIncomingDamage(Player victim, Entity attacker, EntityDamageByEntityEvent event) {
        if(attacker instanceof Player) {
            Player attackingPlayer = ((Player) attacker);

            ItemStack itemStack = attackingPlayer.getItemInHand();
            if(itemStack == null || itemStack.getType() == Material.AIR) return;
            if(itemStack.getType().name().endsWith("_AXE")) super.getDamageHandler().reduceDamage(9, event, "Yin Yang Sword");
        }
    }

    @Override
    public Map<Enchantment, Integer> getCustomEnchantments() {
        return new HashMap<Enchantment, Integer>() {{
            put(EnchantRegister.getInstance().getEnchantmentFromID("divineimmolation"), 4);
            put(EnchantRegister.getInstance().getEnchantmentFromID("execute"), 8);
            put(EnchantRegister.getInstance().getEnchantmentFromID("rage"), 6);
            put(EnchantRegister.getInstance().getEnchantmentFromID("doublestrike"), 3);
            put(EnchantRegister.getInstance().getEnchantmentFromID("devour"), 4);
            put(EnchantRegister.getInstance().getEnchantmentFromID("lifesteal"), 5);
            put(EnchantRegister.getInstance().getEnchantmentFromID("silence"), 4);
            put(EnchantRegister.getInstance().getEnchantmentFromID("enrage"), 3);
            put(EnchantRegister.getInstance().getEnchantmentFromID("inversion"), 4);
        }};
    }

    @Override
    public Map<org.bukkit.enchantments.Enchantment, Integer> getVanillaEnchantments() {
        return new HashMap<org.bukkit.enchantments.Enchantment, Integer>() {{
            put(org.bukkit.enchantments.Enchantment.DAMAGE_ALL, 6);
            put(org.bukkit.enchantments.Enchantment.DURABILITY, 2);
            put(org.bukkit.enchantments.Enchantment.FIRE_ASPECT, 2);
        }};
    }
}