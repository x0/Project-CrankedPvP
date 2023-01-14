package net.crankedpvp.staritems.staritems;

import net.crankedpvp.staritems.struct.ArmorType;
import net.crankedpvp.staritems.struct.StarItem;
import org.bukkit.Material;

import java.util.Arrays;
import java.util.List;

public class Nitro extends StarItem {
    @Override
    public String getName() {
        return "Nitro";
    }

    @Override
    public Material getHeldMaterial() {
        return Material.TNT;
    }

    @Override
    public Material getVisualMaterial() {
        return Material.TNT;
    }

    @Override
    public short getData() {
        return 0;
    }

    @Override
    public String getDisplayName() {
        return "&c&lN&4&lI&c&lT&4&lR&c&lO";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&fBecome one with the destruction and display",
                "&fsuperb amount of blasting powder.",
                ""
        );
    }

    @Override
    public List<String> getAbilities() {
        return Arrays.asList(
                "Immune to Divine Immolation cooldown",
                "Tactical Nuke ability",
                "-50% Soul Gem Usage"
        );
    }

    @Override
    public ArmorType getArmorType() {
        return ArmorType.HELMET;
    }
}
