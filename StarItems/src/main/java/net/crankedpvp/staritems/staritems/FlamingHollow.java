package net.crankedpvp.staritems.staritems;

import net.crankedpvp.staritems.struct.StarItem;
import org.bukkit.Material;
import org.bukkit.entity.Player;

import java.util.Arrays;
import java.util.List;

public class FlamingHollow extends StarItem {
    @Override
    public String getName() {
        return "Flaming Hollow";
    }

    @Override
    public Material getMaterial() {
        return Material.JACK_O_LANTERN;
    }

    @Override
    public String getDisplayName() {
        return "&6&lFlaming Hollow";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&fHarness the power of this pumpkin",
                "&fbecome an unstoppable scarecrow",
                ""
        );
    }

    @Override
    public List<String> getAbilities() {
        return Arrays.asList("Immunity to freezes.", "Permanent Speed IV effect.");
    }

    @Override
    public void procAbility(Player player) {

    }
}
