package net.crankedpvp.staritems.staritems;

import net.crankedpvp.staritems.struct.ArmorType;
import net.crankedpvp.staritems.struct.StarItem;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

import java.util.Arrays;
import java.util.List;

public class PortableBard extends StarItem {
    @Override
    public String getName() {
        return "Portable Bard";
    }

    @Override
    public Material getHeldMaterial() {
        return Material.GOLD_INGOT;
    }

    @Override
    public Material getVisualMaterial() {
        return Material.GOLD_HELMET;
    }

    @Override
    public short getData() {
        return 0;
    }

    @Override
    public String getDisplayName() {
        return "&6&lPortable Bard";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&fHow are you using bard effects",
                "&fwith a diamond set...? wow.",
                ""
        );
    }

    @Override
    public List<String> getAbilities() {
        return Arrays.asList("Ability to use bard buffs", "+35% Incoming Damage");
    }

    @Override
    public ArmorType getArmorType() {
        return ArmorType.HELMET;
    }

    @Override
    public void onIncomingDamage(Player victim, Entity attacker, EntityDamageByEntityEvent event) {
        if(attacker instanceof Player) {
            super.getDamageHandler().increaseDamage(35, event, this.getName());
        }
    }
}
