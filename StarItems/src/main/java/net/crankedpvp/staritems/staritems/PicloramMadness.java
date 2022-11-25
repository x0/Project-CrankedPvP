package net.crankedpvp.staritems.staritems;

import net.crankedpvp.staritems.struct.ArmorType;
import net.crankedpvp.staritems.struct.StarItem;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

import java.util.Arrays;
import java.util.List;

public class PicloramMadness extends StarItem {
    @Override
    public String getName() {
        return "Picloram Madness";
    }

    @Override
    public Material getMaterial() {
        return Material.CACTUS;
    }

    @Override
    public short getData() {
        return 0;
    }

    @Override
    public String getDisplayName() {
        return "&2&lPicloram Madness";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&fThe final stop to cactus...",
                "&fImmunity is granted, tick tick.",
                ""
        );
    }

    @Override
    public List<String> getAbilities() {
        return Arrays.asList("Immunity to cactus enchant", "+5% Outgoing Damage");
    }

    @Override
    public List<ArmorType> getArmorTypes() {
        return Arrays.asList(
                ArmorType.HELMET
        );
    }

    public void onOutgoingDamage(Player attacker, Entity victim, EntityDamageByEntityEvent event) {
        if (victim instanceof Player) {
                super.getDamageHandler().increaseDamage(5, event, "PicloramMadness");
        }
    }
}
