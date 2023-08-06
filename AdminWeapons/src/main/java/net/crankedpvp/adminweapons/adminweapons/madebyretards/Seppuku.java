package net.crankedpvp.adminweapons.adminweapons.madebyretards;

import net.crankedpvp.adminweapons.struct.AdminWeapon;
import net.crankedpvp.adminweapons.struct.ICustomEnchantments;
import net.crankedpvp.adminweapons.struct.ICustomItems;
import net.crankedpvp.adminweapons.struct.IVanillaEnchantments;
import net.crankedpvp.crankedenchants.struct.EnchantRegister;
import net.crankedpvp.crankedutils.interfaces.Weighable;
import net.crankedpvp.crankedutils.utils.PVPUtils;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Seppuku extends AdminWeapon implements IVanillaEnchantments, ICustomEnchantments, ICustomItems, Weighable {

    @Override
    public String getName() {
        return "Seppuku";
    }

    @Override
    public Material getMaterial() {
        return Material.DIAMOND_SWORD;
    }

    @Override
    public String getDisplayName() {
        return "&f&ki&r&4❃&f&ki&r &4&lSeppuku &f&ki&r&4❃&f&ki&r";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "",
                "&4Abilities:",
                " &f• Deal +7.5% damage to enemies wielding swords",
                " &f• +15% Critical Strike Damage",
                "",
                "&4Samurai's who held their pride in war",
                "&4committed the act known as \"Seppuku\", will you",
                "&4fight to the death or commit Seppuku?"

        );
    }

    @Override
    public Map<net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment, Integer> getCustomEnchantments() {
        return new HashMap<net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment, Integer>() {{
            put(EnchantRegister.getInstance().getEnchantmentFromID("divineimmolation"), 4);

            put(EnchantRegister.getInstance().getEnchantmentFromID("rage"), 6);
            put(EnchantRegister.getInstance().getEnchantmentFromID("lifesteal"), 5);
            put(EnchantRegister.getInstance().getEnchantmentFromID("doublestrike"), 3);

            put(EnchantRegister.getInstance().getEnchantmentFromID("enrage"), 3);
            put(EnchantRegister.getInstance().getEnchantmentFromID("dominate"), 4);
            put(EnchantRegister.getInstance().getEnchantmentFromID("enrage"), 3);
            put(EnchantRegister.getInstance().getEnchantmentFromID("execute"), 8);
            put(EnchantRegister.getInstance().getEnchantmentFromID("solitude"), 3);
            put(EnchantRegister.getInstance().getEnchantmentFromID("deepwounds"), 3);
            put(EnchantRegister.getInstance().getEnchantmentFromID("insomnia"), 7);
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
    public void onOutgoingDamage(Player attacker, Entity victim, EntityDamageByEntityEvent event) {
        if (victim instanceof Player) {
            Player vic = (Player) victim;
            if(PVPUtils.isCritical(attacker))super.getDamageHandler().increaseDamage(15, event, this.getName() + " Critical");
            if(vic.getItemInHand() == null) return;
            if(vic.getItemInHand().getType() == Material.AIR) return;
            if(!vic.getItemInHand().getType().name().endsWith("_SWORD")) return;
            super.getDamageHandler().increaseDamage(7.5, event, this.getName() + " Wielding Sword");
        }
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
        return 2;
    }
}