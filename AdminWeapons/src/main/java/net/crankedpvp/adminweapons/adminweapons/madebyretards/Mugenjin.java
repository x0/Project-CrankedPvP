package net.crankedpvp.adminweapons.adminweapons.madebyretards;

import net.crankedpvp.adminweapons.cooldowns.AbilityCooldown;
import net.crankedpvp.adminweapons.struct.*;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedarmor.struct.ArmorSetRegister;
import net.crankedpvp.crankedenchants.struct.EnchantRegister;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedutils.interfaces.Weighable;
import net.crankedpvp.crankedutils.utils.CooldownUtils;
import net.crankedpvp.crankedutils.utils.PVPUtils;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Mugenjin extends AdminWeapon implements IVanillaEnchantments, ICustomEnchantments, ICustomItems, IArmorSet, Weighable {

    @Override
    public String getName() {
        return "Mugenjin";
    }

    @Override
    public Material getMaterial() {
        return Material.DIAMOND_SWORD;
    }

    @Override
    public String getDisplayName() {
        return "&f&ki&r&d&lホ&f&ki&r &d&lM&f&lu&d&lg&f&le&d&ln&d&l&f&lj&d&li&f&ln &f&ki&r&d&lホ&f&ki&r";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                " &d• &fAbyss slashing ability.",
                "",
                "&dMugenjin, also known as \"the call from the abyss\"",
                "&dopens a rift in the abyss dealing major damage. "

        );
    }

    @Override
    public Map<Enchantment, Integer> getCustomEnchantments() {
        return new HashMap<Enchantment, Integer>() {{
            put(EnchantRegister.getInstance().getEnchantmentFromID("divineimmolation"), 4);

            put(EnchantRegister.getInstance().getEnchantmentFromID("rage"), 6);
            put(EnchantRegister.getInstance().getEnchantmentFromID("lifesteal"), 5);
            put(EnchantRegister.getInstance().getEnchantmentFromID("doublestrike"), 4);
            put(EnchantRegister.getInstance().getEnchantmentFromID("inversion"), 4);

            put(EnchantRegister.getInstance().getEnchantmentFromID("enrage"), 3);
            put(EnchantRegister.getInstance().getEnchantmentFromID("execute"), 7);
            put(EnchantRegister.getInstance().getEnchantmentFromID("solitude"), 3);
            put(EnchantRegister.getInstance().getEnchantmentFromID("paralyze"), 4);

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
            if(CooldownUtils.isCooldownActive(attacker, "mugenjin")) return;
            if(Math.random() > 0.02) return;
            CooldownUtils.registerCooldown(attacker, new AbilityCooldown("mugenjin", 60));
            super.getDamageHandler().increaseDamage(15, event, this.getName() + " Abyss Slash");

            Location location = victim.getLocation();
            victim.getWorld().strikeLightning(location);
            this.getAdminWeaponsPlugin().getServer().getScheduler().runTaskLater(this.getAdminWeaponsPlugin(), () -> PVPUtils.strikeLightningCircle(location), 30L);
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
    public ArmorSet getArmorSet() {
        return ArmorSetRegister.getInstance().getArmorSetFromID("wraith");
    }

    @Override
    public int getWeight() {
        return 11;
    }
}