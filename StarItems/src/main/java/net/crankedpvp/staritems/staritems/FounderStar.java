package net.crankedpvp.staritems.staritems;

import net.crankedpvp.staritems.StarItemsPlugin;
import net.crankedpvp.staritems.struct.ArmorType;
import net.crankedpvp.staritems.struct.StarItem;
import org.bukkit.Material;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

public class FounderStar extends StarItem {
    @Override
    public String getName() {
        return "Founder Star";
    }

    @Override
    public Material getHeldMaterial() {
        return Material.PRISMARINE_SHARD;
    }

    @Override
    public Material getVisualMaterial() {
        return Material.SEA_LANTERN;
    }

    @Override
    public short getData() {
        return 0;
    }

    @Override
    public String getDisplayName() {
        return "&4&lFounder Star";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&fEquip yourself with the abilities of",
                "&fall the currently unvaulted star items",
                ""
        );
    }

    @Override
    public List<String> getAbilities() {
        List<String> abilities = new ArrayList<>();
        Collection<StarItem> starItems = StarItemsPlugin.getInstance().getStarItemManager().getStarItems();
        List<String> names = starItems.stream()
                .filter(starItem -> !starItem.getName().toLowerCase().contains("founder"))
                .map(StarItem::getDisplayName)
                .sorted()
                .collect(Collectors.toList());
        for(String name : names) {
            abilities.add(name + " Abilities");
        }
        return abilities;
    }

    @Override
    public ArmorType getArmorType() {
        return ArmorType.HELMET;
    }



}
