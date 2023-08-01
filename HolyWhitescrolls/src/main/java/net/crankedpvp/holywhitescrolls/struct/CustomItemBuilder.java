package net.crankedpvp.holywhitescrolls.struct;

import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public class CustomItemBuilder {

    public static ItemStack buildHolyWhiteScroll(int amount) {
        ItemStack itemStack = new ItemBuilder(Material.PAPER, "&6&lHoly White Scroll",
                "&7A legendary reward that can be",
                "&7applied to armor & weapons to",
                "&7give a 100% chance of not losing",
                "&7the blessed item upon death.",
                "",
                "&7However, there are some items which",
                "&7can block your holy white scroll",
                "&7from saving your item upon death.",
                "",
                "&7&oPlace this on an item to protect it."
        )
                .setAmount(amount)
                .colorize()
                .build();
        /*
        ItemStack itemStack = new ItemBuilder(Material.PAPER, "&8» &6&lHoly White Scroll&8 «",
                    "",
                    "&fThis scroll can be applied to any piece",
                    "&fof equipement and gives a 100% chance",
                    "&fof not losing the item on death.",
                    "",
                    "&fThe item must have a &2&lWhite Scroll",
                    "&fapplied on it already.",
                    "",
                    "&7&oPlace this on an item to protect it."
                )
                .setAmount(amount)
                .colorize()
                .build();

         */

        NBTItem nbtItem = new NBTItem(itemStack);
        nbtItem.setString("crankedCustomItem", "holyWhiteScroll");
        return nbtItem.getItem();
    }

    public static ItemStack buildHolyWater(int amount, int max) {
        ItemStack itemStack = new ItemBuilder(Material.PAPER, "&6&lHoly Water [&eMax: " + max + "&6&l]",
                    "&eA rare consumable that increases",
                    "&ethe amount of holy white scrolls",
                    "&ewhich can be applied to an item."
                )
                .setAmount(amount)
                .colorize()
                .build();

        NBTItem nbtItem = new NBTItem(itemStack);
        nbtItem.setString("crankedCustomItem", "holyWater");
        nbtItem.setInteger("holyWaterMax", max);
        return nbtItem.getItem();
    }
}
