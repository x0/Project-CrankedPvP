package net.crankedpvp.holywhitescrolls.struct;

import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public class CustomItemBuilder {

    public ItemStack buildHolyWhitescroll(int amount) {
        ItemStack itemStack = new ItemBuilder(Material.PAPER, "&6&lHoly White Scroll",
                "&7A legendary reward that can be",
                "&7applied to armor & weapons to",
                "&7give a 100% chance of not losing",
                "&7the blessed item upon death",
                "",
                "&7However, there are items that",
                "&7can block a holy white scroll from",
                "&7saving your item upon death").colorize().build();
        itemStack.setAmount(amount);

        NBTItem nbtItem = new NBTItem(itemStack);
        nbtItem.setString("crankedCustomItem", "holyWhiteScroll");
        return nbtItem.getItem();
    }

    public ItemStack buildHolyWater(int amount, int max) {
        ItemStack itemStack = new ItemBuilder(Material.PAPER, "&6&lHoly Water [&eMax: " + max + "&6&l]",
                "&eA rare consumable that increases",
                "&ethe amount of holy white scrolls",
                "&ewhich can be applied to an item.").colorize().build();
        itemStack.setAmount(amount);
        NBTItem nbtItem = new NBTItem(itemStack);
        nbtItem.setString("crankedCustomItem", "holyWater");
        nbtItem.setInteger("holyWaterMax", max);
        return nbtItem.getItem();
    }
}
