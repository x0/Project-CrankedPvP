package net.crankedpvp.crankedcore.utils;

import de.tr7zw.nbtapi.NBTCompound;
import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedutils.utils.NumberUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;


public class ExpBottleAPI {

    public static ItemStack getXpBottle(int xpAmount, Player player) {
        ItemStack expBottle = new ItemBuilder(Material.EXP_BOTTLE, "&a&lExperience Bottle")
                .addLore("&2Amount: &f" + NumberUtils.formatMoney(xpAmount) + " XP")
                .addLore("&2Enchanter: &f" + player.getName())
                .colorize()
                .build();
        NBTItem item = new NBTItem(expBottle);
        NBTCompound compound = item.getOrCreateCompound("EXP_BOTTLE");
        compound.setInteger("expAmount", xpAmount);
        return item.getItem();
    }

    public static boolean isXpBottle(ItemStack itemStack) {
        if (itemStack==null) return false;
        if (itemStack.getType() != Material.EXP_BOTTLE) return false;
        if (!itemStack.hasItemMeta()) return false;
        if (!itemStack.getItemMeta().hasLore()) return false;
        NBTItem nbtItem = new NBTItem(itemStack);
        return nbtItem.getCompound("EXP_BOTTLE") != null;
    }

    public static int getXpAmount(ItemStack xpBottle) {
        NBTItem nbtItem = new NBTItem(xpBottle);
        NBTCompound compound = nbtItem.getCompound("EXP_BOTTLE");
        return compound.getInteger("expAmount");
    }

}
