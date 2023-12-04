package net.crankedpvp.staritems.staritems.cosmic;

import net.crankedpvp.staritems.struct.ArmorType;
import net.crankedpvp.staritems.struct.StarItem;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

import java.util.Arrays;
import java.util.List;

public class CosmicOlympus extends StarItem {
    @Override
    public String getName() {
        return "Olympus";
    }

    @Override
    public Material getHeldMaterial() {
        return Material.BEACON;
    }

    @Override
    public Material getVisualMaterial() {
        return Material.BEACON;
    }

    @Override
    public short getData() {
        return 0;
    }

    @Override
    public String getDisplayName() {
        return "&3&lO&b&ll&3&ly&b&lm&3&lp&b&lu&3&ls";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&fThe gates of olympus await you...",
                ""
        );
    }

    @Override
    public List<String> getAbilities() {
        return Arrays.asList(
                "-3.5% Incoming Damage",
                "+3% Outgoing Damage",
                "Immune to titan pet",
                "66% Holy White Scroll Negation"
        );
    }

    @Override
    public ArmorType getArmorType() {
        return ArmorType.HELMET;
    }

    @Override
    public void onIncomingDamage(Player victim, Entity attacker, EntityDamageByEntityEvent event) {
        if(attacker instanceof Player) {
            super.getDamageHandler().reduceDamage(3.5, event, "Olympus");
        }
    }

    @Override
    public void onOutgoingDamage(Player attacker, Entity victim, EntityDamageByEntityEvent event) {
        if(victim instanceof Player) {
            super.getDamageHandler().increaseDamage(3, event, "Olympus");
        }
    }
}
