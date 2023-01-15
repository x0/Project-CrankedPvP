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

public class Radiant extends StarItem {
    @Override
    public String getName() {
        return "Radiant";
    }

    @Override
    public Material getHeldMaterial() {
        return Material.LEATHER_CHESTPLATE;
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
        return StringUtils.rainbowify("BONANZA");
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&fTurns your chestplate into a Gaming Chestplate",
                ""
        );
    }

    @Override
    public List<String> getAbilities() {
        return Arrays.asList(
                ""
                "paki bomb ability"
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
