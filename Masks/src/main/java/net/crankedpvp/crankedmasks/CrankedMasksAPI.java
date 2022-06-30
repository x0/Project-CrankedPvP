package net.crankedpvp.crankedmasks;

import de.tr7zw.nbtapi.NBTCompound;
import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedmasks.struct.Mask;
import net.crankedpvp.crankedmasks.struct.MasksRegister;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public class CrankedMasksAPI {

    public static Mask getMaskFromItem(ItemStack item) {
        if(item == null || item.getType() == Material.AIR)
            return null;
        if(item.getType() != Material.SKULL_ITEM)
            return null;
        NBTItem wrapper = new NBTItem(item);
        if(!wrapper.hasKey("cosmicType") || !wrapper.getString("cosmicType").equals("mask"))
            return null;
        NBTCompound compound = wrapper.getOrCreateCompound("cosmicData");
        if(!compound.hasKey("maskType"))
            return null;
        return MasksRegister.getInstance().getMaskFromID(compound.getString("maskType"));
    }

    public static boolean itemHasMaskEquipped(ItemStack item) {
        if(!ItemUtils.isHelmet(item)) return false;

        NBTItem compound = new NBTItem(item);

        if(compound.hasKey("cosmicType") && compound.getString("cosmicType").equals("mask")) return false;

        NBTCompound cosmicData = compound.getOrCreateCompound("cosmicData");
        return cosmicData.hasKey("maskType");
    }

    public static Mask getMaskOnItem(ItemStack item) {
        if (!ItemUtils.isHelmet(item)) return null;
        return MasksRegister.getInstance().getMaskFromID(new NBTItem(item).getOrCreateCompound("cosmicData").getString("maskType"));
    }

    public static boolean isMask(ItemStack item) {
        if (ItemUtils.isAirOrNull(item)) return false;

        NBTItem nbtItem = new NBTItem(item);
        if (!nbtItem.hasKey("cosmicType")) return false;
        return nbtItem.getString("cosmicType").equals("mask");
    }
}
