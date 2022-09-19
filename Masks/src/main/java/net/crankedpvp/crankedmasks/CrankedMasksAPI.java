package net.crankedpvp.crankedmasks;

import de.tr7zw.nbtapi.NBTCompound;
import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedmasks.struct.Mask;
import net.crankedpvp.crankedmasks.struct.MasksRegister;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class CrankedMasksAPI {

    public static List<Mask> getMaskFromItem(ItemStack item) {
        if (!ItemUtils.isSkull(item)) return null;

        NBTItem wrapper = new NBTItem(item);
        if(!wrapper.hasKey("cosmicType") || !wrapper.getString("cosmicType").equals("mask"))
            return null;
        NBTCompound compound = wrapper.getOrCreateCompound("cosmicData");
        if(!compound.hasKey("maskType"))
            return null;
        List<Mask> masks = new ArrayList<>();
        for(String string : compound.getString("maskType").split(",")) {
            masks.add(MasksRegister.getInstance().getMaskFromID(string));
        }
        return masks;
    }

    public static boolean hasMaskEquipped(Player player, Mask mask) {
        if (player.getInventory().getHelmet() == null) return false;
        ItemStack helmet = player.getInventory().getHelmet();
        if (!itemHasMaskEquipped(helmet)) return false;
        return getMasksOnItem(helmet).contains(mask);
    }

    public static boolean itemHasMaskEquipped(ItemStack item) {
        if(!ItemUtils.isHelmet(item)) return false;

        NBTItem compound = new NBTItem(item);

        if(compound.hasKey("cosmicType") && compound.getString("cosmicType").equals("mask")) return false;

        NBTCompound cosmicData = compound.getOrCreateCompound("cosmicData");
        return cosmicData.hasKey("maskType");
    }

    public static List<Mask> getMasksOnItem(ItemStack item) {
        if (!ItemUtils.isHelmet(item)) return null;
        List<Mask> masks = new ArrayList<>();
        for(String string : new NBTItem(item).getOrCreateCompound("cosmicData").getString("maskType").split(",")) {
            masks.add(MasksRegister.getInstance().getMaskFromID(string));
        }
        return masks;
    }

    public static boolean isMask(ItemStack item) {
        if (!ItemUtils.isSkull(item)) return false;

        NBTItem nbtItem = new NBTItem(item);
        if (!nbtItem.hasKey("cosmicType")) return false;
        return nbtItem.getString("cosmicType").equals("mask");
    }
}
