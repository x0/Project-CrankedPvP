package net.crankedpvp.crankedmasks;

import de.tr7zw.nbtapi.NBTCompound;
import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedmasks.struct.MaskType;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public class CrankedMasksAPI {
    public static MaskType getMaskTypeFromItem(ItemStack item) {
        if(item == null || item.getType() == Material.AIR)
            return null;
        if(item.getType() != Material.SKULL_ITEM)
            return null;
        NBTItem wrapper = new NBTItem(item);
        if(!wrapper.hasKey("cosmicType") || !wrapper.getString("cosmicType").equals("mask"))
            return null;
        NBTCompound cosmicData = wrapper.getOrCreateCompound("cosmicData");
        if(!cosmicData.hasKey("maskType"))
            return null;
        return MaskType.valueOf(cosmicData.getString("maskType"));
    }

    public static boolean itemHasMaskEquipped(ItemStack item) {
        if(item == null || item.getType() == Material.AIR)
            return false;
        if(!item.getType().name().contains("_HELMET"))
            return false;
        NBTItem wrapper = new NBTItem(item);
        if(wrapper.hasKey("cosmicType") && wrapper.getString("cosmicType").equals("mask"))
            return false;
        NBTCompound cosmicData = wrapper.getOrCreateCompound("cosmicData");
        return cosmicData.hasKey("maskType");
    }

    public static MaskType getMaskOnItem(ItemStack item) {
        return MaskType.valueOf(new NBTItem(item).getOrCreateCompound("cosmicData").getString("maskType"));
    }
}
