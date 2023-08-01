package net.crankedpvp.staritems.staritems;

import net.crankedpvp.staritems.struct.ArmorType;
import net.crankedpvp.staritems.struct.StarItem;
import org.bukkit.Material;
import org.bukkit.entity.Player;

import java.util.Arrays;
import java.util.List;

public class BlackoutBlindfold extends StarItem {
    @Override
    public String getName() {
        return "Blackout Blindfold";
    }

    @Override
    public Material getHeldMaterial() {
        return Material.IRON_PLATE;
    }

    @Override
    public Material getVisualMaterial() {
        return Material.IRON_PLATE;
    }

    @Override
    public short getData() {
        return 0;
    }

    @Override
    public String getDisplayName() {
        return "&c&lBlackout Blindfold";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&fA pitch-black blindfold that",
                "&fenlightens your body",
                ""
        );
    }

    @Override
    public List<String> getAbilities() {
        return Arrays.asList(
                "Immune to blindness",
                "+35% Silence Duration",
                "50% Chance to block galactic visor phoenix"
        );
    }

    @Override
    public ArmorType getArmorType() {
        return ArmorType.HELMET;
    }


    @Override
    public void onEquip(Player player) {
    }

    @Override
    public void onUnequip(Player player) {
    }

}
