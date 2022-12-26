package net.crankedpvp.crankedmasks;

import de.tr7zw.nbtapi.NBTCompound;
import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedmasks.struct.Mask;
import net.crankedpvp.crankedmasks.struct.MasksRegister;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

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

    public static boolean hasMaskEquipped(Player player, String maskID) {
        if (player.getInventory().getHelmet() == null) return false;
        ItemStack helmet = player.getInventory().getHelmet();
        if (!itemHasMaskEquipped(helmet)) return false;
        return getMasksOnItem(helmet).contains(CrankedMasks.getInstance().getMasksRegister().getMaskFromID(maskID));
    }

    public static boolean itemHasMaskEquipped(ItemStack item) {
        if(!ItemUtils.isHelmet(item)) return false;

        NBTItem compound = new NBTItem(item);

        if(compound.hasKey("cosmicType") && compound.getString("cosmicType").equals("mask")) return false;

        NBTCompound cosmicData = compound.getOrCreateCompound("cosmicData");
        return cosmicData.hasKey("maskType");
    }

    @Nullable
    public static List<Mask> getMasksOnItem(ItemStack item) {
        if (!ItemUtils.isHelmet(item)) return null;
        List<Mask> masks = new ArrayList<>();
        NBTItem nbtItem = new NBTItem(item);
        if(!nbtItem.hasNBTData()) return null;
        NBTCompound nbtCompound = nbtItem.getCompound("cosmicData");
        if(nbtCompound == null) return null;
        if(!nbtCompound.hasKey("maskType")) return null;
        for(String string : nbtCompound.getString("maskType").split(",")) {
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

    public static ItemStack remove(ItemStack item) {
        NBTItem nbt = new NBTItem(item);
        NBTCompound cosmicData = nbt.getOrCreateCompound("cosmicData");
        cosmicData.removeKey("maskType");
        item = nbt.getItem();
        List<String> lore = item.getItemMeta().getLore();
        if(lore != null) {
            lore.removeIf(string -> string.startsWith(CC.translate("&7&lATTACHED:")));
            item = new ItemBuilder(item).setLore(lore).build();
        }

        return item;
    }
}
