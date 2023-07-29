package net.crankedpvp.warzonechests.struct.items;

import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public class WarzoneChestPlacerItem {

    private static final String WARZONE_CHEST_NBT = "warzoneChest";
    public static ItemStack getItem() {
        ItemStack warzoneChestPlacer = new ItemBuilder(Material.CHEST)
                .build();

        NBTItem nbtItem = new NBTItem(warzoneChestPlacer);
        nbtItem.setString("CosmicData", WARZONE_CHEST_NBT);
        return nbtItem.getItem();
    }

    public static boolean isWarzoneChestPlace(ItemStack itemStack) {
        if (ItemUtils.isAirOrNull(itemStack)) return false;
        if (itemStack.getType() != Material.CHEST) return false;

        NBTItem nbtItem = new NBTItem(itemStack);

        if (!nbtItem.hasKey("CosmicData")) return false;

        return nbtItem.getString("CosmicData").equals(WARZONE_CHEST_NBT);
    }
}
