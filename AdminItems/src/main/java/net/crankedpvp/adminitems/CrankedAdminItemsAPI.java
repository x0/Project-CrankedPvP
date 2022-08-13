package net.crankedpvp.adminitems;

import de.tr7zw.nbtapi.NBTCompound;
import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.adminitems.struct.AdminItem;
import net.crankedpvp.adminitems.struct.AdminItemRegister;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import org.bukkit.inventory.ItemStack;

public class CrankedAdminItemsAPI {

    public static boolean isAdminItem(ItemStack itemStack) {
        if (!ItemUtils.isSkull(itemStack)) return false;

        NBTItem nbtItem = new NBTItem(itemStack);

        if (!nbtItem.hasKey("cosmicType")) return false;
        return nbtItem.getString("cosmicType").equals("adminItem");
    }

    public static AdminItem getAdminItemFromItem(ItemStack itemStack) {
        NBTItem nbtItem = new NBTItem(itemStack);

        NBTCompound compound = nbtItem.getCompound("cosmicData");
        String adminItemType = compound.getString("adminItemType");

        return AdminItemRegister.getInstance().getAdminItemFromID(adminItemType);
    }

    public static int getUsesFromFromItem(ItemStack itemStack) {
        NBTItem nbtItem = new NBTItem(itemStack);

        NBTCompound compound = nbtItem.getCompound("cosmicData");
        return compound.getInteger("adminItemUses");
    }

    public static ItemStack decreaseUsesFromFromItem(ItemStack itemStack) {
        NBTItem nbtItem = new NBTItem(itemStack);

        NBTCompound compound = nbtItem.getCompound("cosmicData");
        final int uses = compound.getInteger("adminItemUses");
        compound.setInteger("adminItemUses", uses-1);
        return nbtItem.getItem();
    }


}
