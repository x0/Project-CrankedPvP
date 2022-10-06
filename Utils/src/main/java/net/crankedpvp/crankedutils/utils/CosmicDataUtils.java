package net.crankedpvp.crankedutils.utils;

import de.tr7zw.nbtapi.NBTItem;
import org.bukkit.inventory.ItemStack;

public class CosmicDataUtils {

    public static ItemStack addStringWithCosmicData(ItemStack itemStack, String string) {
        if(itemStack == null) return null;
        NBTItem nbtItem = new NBTItem(itemStack);
        nbtItem.getOrCreateCompound("cosmicData").setString("crankedCustomItem", string);
        return nbtItem.getItem();
    }

    public static String getStringFromCosmicData(ItemStack itemStack) {
        if(itemStack == null) return null;
        NBTItem nbtItem = new NBTItem(itemStack);
        if(!nbtItem.hasNBTData()) return "null";
        if(nbtItem.getCompound("cosmicData") == null) return "null";
        if(!nbtItem.hasKey("crankedCustomItem")) return "null";
        return nbtItem.getCompound("cosmicData").getString("crankedCustomItem");
    }

}
