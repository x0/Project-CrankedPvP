package net.crankedpvp.underworld.struct.items;

import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import static net.crankedpvp.underworld.struct.wavespawner.UnderworldStrings.COSMIC_DATA;
import static net.crankedpvp.underworld.struct.wavespawner.UnderworldStrings.LEVEL_SKIP_ITEM_ID;

public class UnderworldLevelSkip {

    public static Material LEVEL_SKIP_MATERIAL = Material.BLAZE_POWDER;

    public static ItemStack getItem(int amount) {
        ItemBuilder itemBuilder = new ItemBuilder(LEVEL_SKIP_MATERIAL)
                .setAmount(amount)
                .setName("&4&lUnderworld Level Skip")
                .setLore(
                        "&7&oAncient item used to",
                        "&7&oskip an underworld level underworld",
                        "",
                        "&4Usage",
                        "&7Right-Click this item to skip",
                        "&7an underworld level and instantly",
                        "&7unlock the next underworld level."
                )
                .setGlowing()
                .colorize();

        NBTItem nbtItem = new NBTItem(itemBuilder.build());
        nbtItem.setString(COSMIC_DATA, LEVEL_SKIP_ITEM_ID);

        return nbtItem.getItem();
    }
}
