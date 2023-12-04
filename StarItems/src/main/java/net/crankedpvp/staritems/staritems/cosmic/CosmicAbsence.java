package net.crankedpvp.staritems.staritems.cosmic;

import net.crankedpvp.staritems.struct.ArmorType;
import net.crankedpvp.staritems.struct.StarItem;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

import java.util.Arrays;
import java.util.List;

public class CosmicAbsence extends StarItem {
    @Override
    public String getName() {
        return "Absence";
    }

    @Override
    public Material getHeldMaterial() {
        return Material.SNOW_BLOCK;
    }

    @Override
    public Material getVisualMaterial() {
        return Material.SNOW_BLOCK;
    }

    @Override
    public short getData() {
        return 0;
    }

    @Override
    public String getDisplayName() {
        return "&b&lAbsence";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&fThe absence of sound or noise...",
                "&fDo not allow yourself to be silenced",
                ""
        );
    }

    @Override
    public List<String> getAbilities() {
        return Arrays.asList("-25% Silence Duration", "+5% Outgoing Damage");
    }

    @Override
    public ArmorType getArmorType() {
        return ArmorType.HELMET;
    }

    public void onOutgoingDamage(Player attacker, Entity victim, EntityDamageByEntityEvent event) {
        if (victim instanceof Player) {
                super.getDamageHandler().increaseDamage(5, event, "Absence");
        }
    }
}
