package net.crankedpvp.staritems.staritems;

import net.crankedpvp.staritems.struct.StarItem;
import org.bukkit.Material;

import java.util.Arrays;
import java.util.List;

public class GalacticVisor extends StarItem {
    @Override
    public String getName() {
        return "Galactic Visor";
    }

    @Override
    public Material getMaterial() {
        return Material.STAINED_GLASS;
    }

    @Override
    public short getData() {
        return 2;
    }

    @Override
    public String getDisplayName() {
        return "&5&lGalactic Visor";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&fBecome one with space, this visor",
                "&fguides you through the cosmoverse.",
                ""
        );
    }

    @Override
    public List<String> getAbilities() {
        return Arrays.asList("75% Holy White Scroll Negation", "Planetary Ability");
    }
}
