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
                " &f• -25% Incoming Silence Duration",
                " &f• +35% Chance to negate enemy holy white scrolls",
                " &f• +3.5% Outgoing Damage to enemy players",
                "",
                "&cQian kun ri yue dao..",
                "&cA limitless hook-sword combo.",
                "&cPrepare for &4death &cif you see me",
                "",
                "&cI am always watching you :)",
                "&7&ozzzzz..."
        );
    }

    @Override
    public void onOutgoingDamage(Player attacker, Entity victim, EntityDamageByEntityEvent event) {
        if (victim instanceof Player) {
            super.getDamageHandler().increaseDamage(3.5, event, "Shuang Gou");
        }
    }

    @Override
    public Map<Enchantment, Integer> getCustomEnchantments() {
        return new HashMap<Enchantment, Integer>() {{
            put(EnchantRegister.getInstance().getEnchantmentFromID("rage"), 7);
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
        return 10;
    }
}