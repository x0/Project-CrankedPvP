package net.crankedpvp.crankedcore.utils;

import de.tr7zw.nbtapi.NBTCompound;
import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedutils.utils.NumberUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class MoneyNotesAPI {
    public static ItemStack getNote(int moneyAmount, Player player) {
        ItemStack expBottle = new ItemBuilder(Material.PAPER, "&6&lBank Note")
                .addLore("&eAmount: &f$" + NumberUtils.formatMoney(moneyAmount))
                .addLore("&eSigner: &f" + player.getName())
                .colorize()
                .build();
        NBTItem item = new NBTItem(expBottle);
        NBTCompound compound = item.getOrCreateCompound("MONEY_NOTE");
        compound.setInteger("moneyAmount", moneyAmount);
        return item.getItem();
    }

    public static boolean isMoneyNote(ItemStack i) {
        if (i==null) return false;
        if (i.getType() != Material.PAPER) return false;
        if (!i.hasItemMeta()) return false;
        if (!i.getItemMeta().hasLore()) return false;
        NBTItem nbtItem = new NBTItem(i);
        return nbtItem.getCompound("MONEY_NOTE") != null;
    }

    public static int getMoneyAmount(ItemStack xpBottle) {
        NBTItem nbtItem = new NBTItem(xpBottle);
        NBTCompound compound = nbtItem.getCompound("MONEY_NOTE");
        return compound.getInteger("moneyAmount");
    }
}
