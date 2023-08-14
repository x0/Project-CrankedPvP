package net.crankedpvp.staritems.staritems;

import net.crankedpvp.staritems.struct.ArmorType;
import net.crankedpvp.staritems.struct.StarItem;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

import java.util.Arrays;
import java.util.List;

public class Frostbite extends StarItem {

    private final static double ABILITY_CHANCE = 0.01;
    @Override
    public String getName() {
        return "Frostbite";
    }

    @Override
    public Material getHeldMaterial() {
        return Material.ICE;
    }

    @Override
    public Material getVisualMaterial() {
        return Material.ICE;
    }

    @Override
    public short getData() {
        return 0;
    }

    @Override
    public String getDisplayName() {
        return "&9&lFrostbite";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&fHarness the power of indestructible ice.",
                "&fProtect yourself with layers of ice",
                "&fand trap others in it's path",
                ""
        );
    }

    @Override
    public List<String> getAbilities() {
        return Arrays.asList(
                "-10% Incoming damage from enemies in water",
                "Immune to Divine Immolation",
                "Water Polaroid Ability"
        );
    }

    @Override
    public void onIncomingDamage(Player victim, Entity attacker, EntityDamageByEntityEvent event) {
        if(attacker instanceof Player) {
            if(victim.getLocation().getBlock().isLiquid())
                super.getDamageHandler().reduceDamage(10, event, "Frostbite");


        }
    }

    @Override
    public void onOutgoingDamage(Player attacker, Entity victim, EntityDamageByEntityEvent event) {
        if(!(victim instanceof Player)) return;
        if (event.isCancelled()) return;
        if(Math.random() > ABILITY_CHANCE) return;
        Player victimPlayer = (Player)victim;
        super.getStarItemsPlugin().getIceTrapAbility().procAbility(attacker, victimPlayer);
    }

    @Override
    public ArmorType getArmorType() {
        return ArmorType.HELMET;
    }
}

