package net.crankedpvp.crankedmasks;

import de.tr7zw.nbtapi.NBTCompound;
import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedmasks.struct.Mask;
import net.crankedpvp.crankedmasks.struct.MasksRegister;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import net.crankedpvp.crankedutils.utils.items.SkullUtils;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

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

    public static boolean isFounderMask(ItemStack item) {
        if (!isMask(item)) return false;
        NBTItem nbtItem = new NBTItem(item);
        return nbtItem.hasKey("founderMask");
    }

    public static ItemStack remove(ItemStack item) {
        NBTItem nbt = new NBTItem(item);
        if(nbt.hasKey("founderMask")) nbt.removeKey("founderMask");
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


    public static ItemStack buildFounderMask() {
        ItemStack skull = SkullUtils.getSkull("eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNTUwMjkyNTc0NjVjNWVhYmZkM2QxOTQwOTcxZTNmZDZlNzYxZWEzYjMxNDlmNmQ5MWM4YzY3NmYwYTVmODgzIn19fQ==");
        ItemBuilder itemBuilder = new ItemBuilder(skull).setName("&4&lFounder Mask");

        itemBuilder.addLoreLine("&fThis mask holds the power of");
        itemBuilder.addLoreLine("&fall current, unvaulted masks");
        itemBuilder.addLoreLine("");
        itemBuilder.addLoreLine("&dAbilities:");
        Collection<Mask> masks = MasksRegister.getInstance().getMasks();
        List<String> names = masks.stream().map(mask -> mask.getDisplayName().replace("§l", "")).sorted().collect(Collectors.toList());
        for(String name : names) {
            itemBuilder.addLoreLine("&f ● " + name + " Abilities");
        }
        itemBuilder.addLoreLine("");

        itemBuilder
                .addLore("&7&oAttach this mask to any helmet")
                .addLore("&7&oto give it a visual override!")
                .addLore("")
                .addLore("&7To attach, place this mask on a helmet.")
                .addLore("&7To unattach, right-click helmet while attached.");

        itemBuilder.colorize().build();

        NBTItem wrapper = new NBTItem(skull);
        wrapper.setString("cosmicType", "mask");
        wrapper.setString("founderMask", "founderMask");
        NBTCompound cosmicData = wrapper.getOrCreateCompound("cosmicData");
        String maskIds = masks.stream().map(Mask::getID).collect(Collectors.joining(","));
        cosmicData.setString("maskType", maskIds);
        return wrapper.getItem();
    }

    public static ItemStack applyFounderMask(ItemStack item) {
        Collection<Mask> masks = MasksRegister.getInstance().getMasks();
        item = new ItemBuilder(item).addLore("&7&lATTACHED: &4&lFounder Mask").colorize().build();
        NBTItem wrapper = new NBTItem(item);
        wrapper.setString("founderMask", "founderMask");
        NBTCompound cosmicData = wrapper.getOrCreateCompound("cosmicData");
        cosmicData.setString("maskType", "founderMask");
        String maskIds = masks.stream().map(Mask::getID).collect(Collectors.joining(","));
        cosmicData.setString("maskType", maskIds);
        return wrapper.getItem();
    }

    public static boolean hasFounderMask(ItemStack clicked) {
        if(!ItemUtils.isHelmet(clicked)) return false;
        NBTItem nbtItem = new NBTItem(clicked);
        return nbtItem.hasKey("founderMask");
    }
}
