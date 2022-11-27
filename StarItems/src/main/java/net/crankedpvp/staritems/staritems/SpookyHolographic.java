package net.crankedpvp.staritems.staritems;

import net.crankedpvp.staritems.struct.ArmorType;
import net.crankedpvp.staritems.struct.StarItem;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

import java.util.Arrays;
import java.util.List;

public class SpookyHolographic extends StarItem {
    @Override
    public String getName() {
        return "Ignited Holograph";
    }

    @Override
    public Material getMaterial() {
        return Material.JACK_O_LANTERN;
    }

    @Override
    public short getData() {
        return 0;
    }

    @Override
    public String getDisplayName() {
        return "&6&lIgnited Holograph";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&fIt may scare you at first, but",
                "&fit holds immense power and must",
                "&fnot be looked past",
                ""
        );
    }

    @Override
    public List<String> getAbilities() {
        return Arrays.asList(
                "Immune to spider pet",
                "+12.5% Outgoing damage to burning enemies"
        );
    }

    @Override
    public ArmorType getArmorType() {
        return ArmorType.HELMET;
    }

    public void onOutgoingDamage(Player attacker, Entity victim, EntityDamageByEntityEvent event) {
        if (victim instanceof Player) {
            if(victim.getFireTicks() <= 0) return;
            super.getDamageHandler().increaseDamage(15, event, "Ignited Holograph");
        }
    }
}
