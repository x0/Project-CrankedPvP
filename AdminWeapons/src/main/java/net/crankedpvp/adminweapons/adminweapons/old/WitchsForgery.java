package net.crankedpvp.adminweapons.adminweapons.old;

import net.crankedpvp.adminweapons.struct.*;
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

public class WitchsForgery extends AdminWeapon implements IVanillaEnchantments, ICustomEnchantments, IHook, ICustomItems {

    @Override
    public String getName() {
        return "Witchs Forgery";
    }

    @Override
    public Material getMaterial() {
        return Material.DIAMOND_HOE;
    }

    @Override
    public String getDisplayName() {
        return "&f&l<&5&l=&d&l-&f&l- &d&lW&5&li&d&lt&5&lc&d&lh&5&l'&d&ls &5&lF&d&lo&5&lr&d&lg&5&le&d&lr&5&ly &f&l-&d&l-&5&l=&f&l>";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "",
                "&5Abilities:",
                " &f• +7% Outgoing Damage to enemy players",
                " &f• +100% Chance to negate enemy holy white scrolls",
                " &f• +100% Chance to block phoenix ability",
                "",
                "&dThe witch awaits you...",
                "&dWhat did you do to upset her?",
                "&dExpect the unexpected, good luck."
        );
    }

    @Override
    public void onOutgoingDamage(Player attacker, Entity victim, EntityDamageByEntityEvent event) {
        if (victim instanceof Player) {
            super.getDamageHandler().increaseDamage(7, event, "Witch Forgery");
        }
    }

    @Override
    public Map<Enchantment, Integer> getCustomEnchantments() {
        return new HashMap<Enchantment, Integer>() {{
            put(EnchantRegister.getInstance().getEnchantmentFromID("deepbleed"), 7);
            put(EnchantRegister.getInstance().getEnchantmentFromID("insanity"), 9);
        }};
    }

    @Override
    public Map<org.bukkit.enchantments.Enchantment, Integer> getVanillaEnchantments() {
        return new HashMap<org.bukkit.enchantments.Enchantment, Integer>() {{
            put(org.bukkit.enchantments.Enchantment.DAMAGE_ALL, 5);
            put(org.bukkit.enchantments.Enchantment.DURABILITY, 3);
            put(org.bukkit.enchantments.Enchantment.FIRE_ASPECT, 2);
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
        return 12;
    }
}