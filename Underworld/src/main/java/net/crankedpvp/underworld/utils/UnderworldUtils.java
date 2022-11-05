package net.crankedpvp.underworld.utils;

import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedenchants.struct.NbtTags;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import org.bukkit.inventory.ItemStack;

public class UnderworldUtils {

    public static boolean isHealingGem(ItemStack itemStack) {
        if (!ItemUtils.isSkull(itemStack)) return false;

        NBTItem nbtItem = new NBTItem(itemStack);

        if (!nbtItem.hasKey(NbtTags.DATA_STRING)) return false;

        return nbtItem.getString(NbtTags.DATA_STRING).equals("healing-gem");
    }
}
