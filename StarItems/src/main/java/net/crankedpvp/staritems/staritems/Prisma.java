package net.crankedpvp.staritems.staritems;

import net.crankedpvp.crankedutils.utils.StringUtils;
import net.crankedpvp.staritems.struct.ArmorType;
import net.crankedpvp.staritems.struct.StarItem;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

import java.util.Arrays;
import java.util.List;

public class Prisma extends StarItem {
    @Override
    public String getName() {
        return "Prisma";
    }

    @Override
    public Material getHeldMaterial() {
        return Material.GHAST_TEAR;
    }

    @Override
    public Material getVisualMaterial() {
        return Material.LEATHER_CHESTPLATE;
    }

    @Override
    public short getData() {
        return 0;
    }

    @Override
    public String getDisplayName() {
        return "&f&ki&r" + StringUtils.rainbowify("PRISMA") + "&f&ki&r&d&l";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&fThe prism is a wonderful discovery.",
                "&fSee the mixture of light in individuality.",
                ""
        );
    }

    @Override
    public List<String> getAbilities() {
        return Arrays.asList(
                "Negates Protection V",
                "10% Chance to reflect Halloweenify Ability",
                "See through Wraith Ability"
        );
    }

    @Override
    public ArmorType getArmorType() {
        return ArmorType.CHESTPLATE;
    }

    @Override
    public void onIncomingDamage(Player victim, Entity attacker, EntityDamageByEntityEvent event) {
    }
}
