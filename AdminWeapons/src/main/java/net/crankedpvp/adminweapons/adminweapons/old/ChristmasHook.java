package net.crankedpvp.adminweapons.adminweapons.old;

import net.crankedpvp.adminweapons.struct.*;
import net.crankedpvp.crankedenchants.struct.EnchantRegister;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ChristmasHook extends AdminWeapon implements IVanillaEnchantments, ICustomEnchantments, ICustomItems, IHook {

    @Override
    public String getName() {
        return "Christmas Hook";
    }

    @Override
    public Material getMaterial() {
        return Material.DIAMOND_HOE;
    }

    @Override
    public String getDisplayName() {
        return "&8&l~=&c&l=-&f&l- &c&lC&f&lh&c&lr&f&li&c&ls&f&lt&c&lm&f&la&c&ls &f&lH&c&lo&f&lo&c&lk &f&l-&c&l-=&8&l=~";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "",
                "&bAbilities:",
                " &f• Deal +8.5% more outgoing damage to enemies",
                " &f• Take -4.5% less incoming damage from enemies",
                " &f• +35% Holy white scroll negation",
                ""
        );
    }

    @Override
    public void onOutgoingDamage(Player attacker, Entity victim, EntityDamageByEntityEvent event) {
        if (victim instanceof Player) {
            super.getDamageHandler().increaseDamage(7.5, event, "Christmas Hook");
        }
    }

    @Override
    public void onIncomingDamage(Player victim, Entity attacker, EntityDamageByEntityEvent event) {
        if(attacker instanceof Player) {
            super.getDamageHandler().reduceDamage(4.5, event, "Christmas Hook");
        }
    }

    @Override
    public Map<Enchantment, Integer> getVanillaEnchantments() {
        return new HashMap<Enchantment, Integer>() {{
            put(org.bukkit.enchantments.Enchantment.DAMAGE_ALL, 5);
            put(org.bukkit.enchantments.Enchantment.DURABILITY, 3);
        }};
    }

    @Override
    public Map<net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment, Integer> getCustomEnchantments() {
        return new HashMap<net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment, Integer>() {{
            put(EnchantRegister.getInstance().getEnchantmentFromID("execute"), 8);
            put(EnchantRegister.getInstance().getEnchantmentFromID("paralyze"), 5);
            put(EnchantRegister.getInstance().getEnchantmentFromID("rage"), 6);
            put(EnchantRegister.getInstance().getEnchantmentFromID("doublestrike"), 3);
            put(EnchantRegister.getInstance().getEnchantmentFromID("divineimmolation"), 4);
            put(EnchantRegister.getInstance().getEnchantmentFromID("insanity"), 8);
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
        return 11;
    }
}