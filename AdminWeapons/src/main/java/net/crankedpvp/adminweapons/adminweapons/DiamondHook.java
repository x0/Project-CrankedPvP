package net.crankedpvp.adminweapons.adminweapons;

import net.crankedpvp.adminweapons.struct.AdminWeapon;
import net.crankedpvp.adminweapons.struct.IHook;
import net.crankedpvp.adminweapons.struct.IVanillaEnchantments;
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

public class DiamondHook extends AdminWeapon implements IVanillaEnchantments, IHook {

    @Override
    public String getName() {
        return "The Diamond Hook";
    }

    @Override
    public Material getMaterial() {
        return Material.DIAMOND_HOE;
    }

    @Override
    public String getDisplayName() {
        return "&8⪼ &b&lThe Diamond Hook &8⪻";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "",
                "&bAbilities:",
                " &f• Deal 10% more armor durability damage",
                " &f• Deal 5% more damage to enemies wielding swords",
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
            if(itemStack.getType().name().endsWith("_SWORD"))
                super.getDamageHandler().increaseDamage(5, event, "Diamond Hook");
        }
    }

    @Override
    public Map<org.bukkit.enchantments.Enchantment, Integer> getVanillaEnchantments() {
        return new HashMap<org.bukkit.enchantments.Enchantment, Integer>() {{
            put(org.bukkit.enchantments.Enchantment.DAMAGE_ALL, 5);
            put(org.bukkit.enchantments.Enchantment.DURABILITY, 3);
        }};
    }
}