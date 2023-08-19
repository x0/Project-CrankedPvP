package net.crankedpvp.staritems.staritems;

import net.crankedpvp.staritems.struct.ArmorType;
import net.crankedpvp.staritems.struct.StarItem;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

import java.util.Arrays;
import java.util.List;

public class Void extends StarItem {
    @Override
    public String getName() {
        return "Void";
    }

    @Override
    public Material getHeldMaterial() {
        return Material.SOUL_SAND;
    }

    @Override
    public Material getVisualMaterial() {
        return Material.SOUL_SAND;
    }

    @Override
    public short getData() {
        return 0;
    }

    @Override
    public String getDisplayName() {
        return "&d&lVoid";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&fConquer the abyss, conquer the void.",
                ""
        );
    }

    @Override
    public List<String> getAbilities() {
        return Arrays.asList("Immune to Abyss Enchant", "Bypass Snow Golem Pet", "Deal +7.5% more damage while wielding a hook");
    }

    @Override
    public ArmorType getArmorType() {
        return ArmorType.HELMET;
    }

    public void onOutgoingDamage(Player attacker, Entity victim, EntityDamageByEntityEvent event) {
        if (victim instanceof Player) {
            super.getDamageHandler().increaseDamage(7.5, event, "Void");
        }
    }
}
