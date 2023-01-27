package net.crankedpvp.underworld.utils;

import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedenchants.struct.NbtTags;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import org.bukkit.inventory.ItemStack;

import static net.crankedpvp.underworld.struct.items.UnderworldLevelSkip.LEVEL_SKIP_MATERIAL;
import static net.crankedpvp.underworld.struct.wavespawner.UnderworldStrings.LEVEL_SKIP_ITEM_ID;

public class UnderworldUtils {

    public static boolean isHealingGem(ItemStack itemStack) {
        if (!ItemUtils.isSkull(itemStack)) return false;

        NBTItem nbtItem = new NBTItem(itemStack);

        if (!nbtItem.hasKey(NbtTags.DATA_STRING)) return false;

        return nbtItem.getString(NbtTags.DATA_STRING).equals("healing-gem");
    }

    public static boolean isLevelSkip(ItemStack itemStack) {
        if (ItemUtils.isAirOrNull(itemStack)) return false;
        if (itemStack.getType() != LEVEL_SKIP_MATERIAL) return false;

        NBTItem nbtItem = new NBTItem(itemStack);

        if (!nbtItem.hasKey(NbtTags.DATA_STRING)) return false;

        return nbtItem.getString(NbtTags.DATA_STRING).equals(LEVEL_SKIP_ITEM_ID);
    }

    public static boolean isTreasureBag(ItemStack itemStack) {
        if (ItemUtils.isAirOrNull(itemStack)) return false;

        NBTItem nbtItem = new NBTItem(itemStack);

        if (!nbtItem.hasKey(NbtTags.DATA_STRING)) return false;

        return nbtItem.getString(NbtTags.DATA_STRING).equals("underworld-treasure-item");
    }
}
