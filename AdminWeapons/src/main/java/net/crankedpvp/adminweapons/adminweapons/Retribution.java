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

public class Retribution extends AdminWeapon implements ICustomEnchantments, IVanillaEnchantments {

    @Override
    public String getName() {
        return "Retribution";
    }

    @Override
    public Material getMaterial() {
        return Material.DIAMOND_SWORD;
    }

    @Override
    public String getDisplayName() {
        return "&f&ki&r&4✦&f&ki&r &c&lR&e&le&c&lt&e&lr&c&li&e&lb&c&lu&e&lt&c&li&e&lo&c&ln &f&ki&r&4✦&f&ki&r";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "",
                "&cAbilities:",
                " &f• +5% Outgoing damage to enemy players",
                " &f• +10% Chance to negate enemy holy white scrolls",
                " &f• Tribute Ability",
                "",
                "&cThe punishment you receive from this",
                "&csword is significant. It's vengeance",
                "&cbrings you fear. Be aware.."
        );
    }

    @Override
    public void onOutgoingDamage(Player attacker, Entity victim, EntityDamageByEntityEvent event) {
        if (victim instanceof Player) {
            super.getDamageHandler().increaseDamage(10, event, this.getName());
        }
    }


    @Override
    public Map<Enchantment, Integer> getCustomEnchantments() {
        return new HashMap<Enchantment, Integer>() {{
            put(EnchantRegister.getInstance().getEnchantmentFromID("divineimmolation"), 4);
            put(EnchantRegister.getInstance().getEnchantmentFromID("lifesteal"), 5);
            put(EnchantRegister.getInstance().getEnchantmentFromID("rage"), 6);
            put(EnchantRegister.getInstance().getEnchantmentFromID("silence"), 4);
            put(EnchantRegister.getInstance().getEnchantmentFromID("doublestrike"), 3);
            put(EnchantRegister.getInstance().getEnchantmentFromID("enrage"), 3);
            put(EnchantRegister.getInstance().getEnchantmentFromID("solitude"), 3);
            put(EnchantRegister.getInstance().getEnchantmentFromID("insomnia"), 7);
            put(EnchantRegister.getInstance().getEnchantmentFromID("execute"), 7);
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
