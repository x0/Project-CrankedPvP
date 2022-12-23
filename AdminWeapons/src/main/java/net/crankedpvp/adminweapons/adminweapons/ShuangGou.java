package net.crankedpvp.adminweapons.adminweapons;

import net.crankedpvp.adminweapons.struct.*;
import net.crankedpvp.crankedenchants.struct.EnchantRegister;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ShuangGou extends AdminWeapon implements IVanillaEnchantments, ICustomEnchantments, IHook, ICustomItems {

    @Override
    public String getName() {
        return "Shuang Gou";
    }

    @Override
    public Material getMaterial() {
        return Material.DIAMOND_HOE;
    }

    @Override
    public String getDisplayName() {
        return "&4&l=&c&l-&f&l- &c&lS&f&lh&c&lu&f&la&c&ln&f&lg &c&lG&f&lo&c&lu &f&l-&c&l-&4&l=";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "",
                "&cAbilities:",
                " &f• +7.5% Outgoing damage to enemies wielding swords or axes",
                " &f• +35% Chance to negate enemy holy white scrolls",
                ""
        );
    }

    @Override
    public void onOutgoingDamage(Player attacker, Entity victim, EntityDamageByEntityEvent event) {
        if (victim instanceof Player) {
            Bukkit.broadcastMessage("gets to here 1");
            super.getDamageHandler().increaseDamage(1, event, "Additional Hook Damage");
            Player victimPlayer = ((Player) victim);
            ItemStack itemStack = victimPlayer.getItemInHand();
            Bukkit.broadcastMessage("gets to here 2");
            if(itemStack == null || itemStack.getType() == Material.AIR) return;
            Bukkit.broadcastMessage("gets to here 3");
            if(itemStack.getType().name().endsWith("_SWORD") || itemStack.getType().name().endsWith("_AXE"))
                super.getDamageHandler().increaseDamage(7.5, event, "Shuang Gou");
        }
    }

    @Override
    public Map<Enchantment, Integer> getCustomEnchantments() {
        return new HashMap<Enchantment, Integer>() {{
            put(EnchantRegister.getInstance().getEnchantmentFromID("rage"), 6);
            put(EnchantRegister.getInstance().getEnchantmentFromID("devour"), 4);
            put(EnchantRegister.getInstance().getEnchantmentFromID("insanity"), 8);
            put(EnchantRegister.getInstance().getEnchantmentFromID("silence"), 4);
            put(EnchantRegister.getInstance().getEnchantmentFromID("bleed"), 6);
            put(EnchantRegister.getInstance().getEnchantmentFromID("doublestrike"), 3);
            put(EnchantRegister.getInstance().getEnchantmentFromID("execute"), 7);
            put(EnchantRegister.getInstance().getEnchantmentFromID("divineimmolation"), 4);
            put(EnchantRegister.getInstance().getEnchantmentFromID("dominate"), 4);
            put(EnchantRegister.getInstance().getEnchantmentFromID("enrage"), 3);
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
        return true;
    }

    @Override
    public int equipWeaponOrb() {
        return 10;
    }
}