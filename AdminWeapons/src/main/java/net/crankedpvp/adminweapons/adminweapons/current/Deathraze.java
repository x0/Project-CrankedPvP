package net.crankedpvp.adminweapons.adminweapons.current;

import net.crankedpvp.adminweapons.cooldowns.AbilityCooldown;
import net.crankedpvp.adminweapons.struct.AdminWeapon;
import net.crankedpvp.adminweapons.struct.ICustomEnchantments;
import net.crankedpvp.adminweapons.struct.ICustomItems;
import net.crankedpvp.adminweapons.struct.IVanillaEnchantments;
import net.crankedpvp.crankedenchants.struct.EnchantRegister;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedutils.interfaces.Weighable;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.CooldownUtils;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Deathraze extends AdminWeapon implements IVanillaEnchantments, ICustomEnchantments, ICustomItems, Weighable {

    @Override
    public String getName() {
        return "Death Raze";
    }

    @Override
    public Material getMaterial() {
        return Material.DIAMOND_AXE;
    }

    @Override
    public String getDisplayName() {
        return "&f&ki&r&b✦&f&ki&r &b&lD&3&le&b&la&3&lt&b&lh &3&lR&b&la&3&lz&b&le &f&ki&r&b✦&f&ki&r";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "",
                "&3Abilities:",
                " &f• Deal +10% damage to enemies wielding swords",
                " &f• +7.5% Holy white scroll negation",
                //" &f• Thunderous Striking Ability",
                "",
                "&3A weapon of mass destruction",
                "&3that razes its opponents to the ground.",
                "&3Wield only with &nbravery&r&3."

        );
    }

    @Override
    public void onOutgoingDamage(Player attacker, Entity victim, EntityDamageByEntityEvent event) {
        if (victim instanceof Player) {
            Player vic = (Player) victim;
            this.tryProcAbility(attacker, vic);
            if(vic.getItemInHand() == null) return;
            if(vic.getItemInHand().getType() == Material.AIR) return;
            if(!vic.getItemInHand().getType().name().endsWith("_SWORD")) return;
            super.getDamageHandler().increaseDamage(10, event, this.getName() + " Wielding Sword");
        }
    }

    private void tryProcAbility(Player attacker, Player victim) {
        if(Math.random() > 0.01) return;
        if(CooldownUtils.isCooldownActive(attacker, "deathrazelightning")) return;
        CooldownUtils.registerCooldown(attacker, new AbilityCooldown("deathrazelightning", 60));
        victim.getWorld().strikeLightning(victim.getLocation());
        victim.damage(1D);
        attacker.sendMessage(CC.translate("&b&lD&3&le&b&la&3&lt&b&lh &3&lR&b&la&3&lz&b&le &8➥ &eThunderous striking emits upon your foes"));
    }

    @Override
    public Map<Enchantment, Integer> getCustomEnchantments() {
        return new HashMap<Enchantment, Integer>() {{
            put(EnchantRegister.getInstance().getEnchantmentFromID("rage"), 6);
            put(EnchantRegister.getInstance().getEnchantmentFromID("antigank"), 4);
            put(EnchantRegister.getInstance().getEnchantmentFromID("devour"), 4);
            put(EnchantRegister.getInstance().getEnchantmentFromID("insanity"), 9);
            put(EnchantRegister.getInstance().getEnchantmentFromID("barbarian"), 4);
            put(EnchantRegister.getInstance().getEnchantmentFromID("silence"), 4);

            put(EnchantRegister.getInstance().getEnchantmentFromID("enrage"), 3);
            put(EnchantRegister.getInstance().getEnchantmentFromID("cleave"), 7);
            put(EnchantRegister.getInstance().getEnchantmentFromID("bleed"), 6);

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
        return 10;
    }

    @Override
    public int getWeight() {
        return 5;
    }
}