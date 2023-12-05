package net.crankedpvp.adminweapons.adminweapons.current;

import net.crankedpvp.adminweapons.struct.AdminWeapon;
import net.crankedpvp.adminweapons.struct.ICustomEnchantments;
import net.crankedpvp.adminweapons.struct.IVanillaEnchantments;
import net.crankedpvp.crankedenchants.struct.EnchantRegister;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedutils.interfaces.Weighable;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Purifier extends AdminWeapon implements ICustomEnchantments, IVanillaEnchantments, Weighable {

    @Override
    public String getName() {
        return "Purifier";
    }

    @Override
    public Material getMaterial() {
        return Material.DIAMOND_SWORD;
    }

    @Override
    public String getDisplayName() {
        return "&f&ki&r&6✦&f&ki&r &6&lP&e&lU&6&lR&e&lI&6&lF&e&lI&6&lE&e&lR &f&ki&r&6✦&f&ki&r";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "",
                "&6Abilities:",
                " &f• Deal +10% damage to all enemies",
                " &f• Deal +5% damage to enemies wielding axes",
                //" &f• Infernal Ability",
                "",
                "&6The return of Tyranny calls for the return of the purifier.",
                "&6A blade of anguish and destruction that",
                "&6ravages through those who oppress..."
        );
    }

    @Override
    public void onOutgoingDamage(Player attacker, Entity victim, EntityDamageByEntityEvent event) {
        if (victim instanceof Player) {
            super.getDamageHandler().increaseDamage(10, event, this.getName());
            Player victimPlayer = (Player)victim;
            ItemStack itemStack = victimPlayer.getItemInHand();
            if(itemStack == null) return;
            if(!itemStack.getType().name().endsWith("_AXE")) return;
            super.getDamageHandler().increaseDamage(5, event, this.getName() + " Axe");
        }
    }

    @Override
    public Map<Enchantment, Integer> getCustomEnchantments() {
        return new HashMap<Enchantment, Integer>() {{
            put(EnchantRegister.getInstance().getEnchantmentFromID("divineimmolation"), 4);
            put(EnchantRegister.getInstance().getEnchantmentFromID("lifesteal"), 6);
            put(EnchantRegister.getInstance().getEnchantmentFromID("rage"), 6);
            put(EnchantRegister.getInstance().getEnchantmentFromID("silence"), 4);
            put(EnchantRegister.getInstance().getEnchantmentFromID("doublestrike"), 3);
            put(EnchantRegister.getInstance().getEnchantmentFromID("enrage"), 3);
            put(EnchantRegister.getInstance().getEnchantmentFromID("solitude"), 3);
            put(EnchantRegister.getInstance().getEnchantmentFromID("iceaspect"), 3);
            put(EnchantRegister.getInstance().getEnchantmentFromID("execute"), 7);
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
    public int getWeight() {
        return 7;
    }
}