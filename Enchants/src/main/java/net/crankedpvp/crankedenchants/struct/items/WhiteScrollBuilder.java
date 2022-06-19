package net.crankedpvp.crankedenchants.struct.items;

import net.crankedpvp.crankedenchants.struct.NbtTags;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import de.tr7zw.nbtapi.NBTItem;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public class WhiteScrollBuilder extends CustomItem {

    public WhiteScrollBuilder() {
        super(NbtTags.WHITE_SCROLL_DATA_STRING);

        ItemStack itemStack = new ItemBuilder(Material.EMPTY_MAP)
                .setName("&fWhite Scroll")
                .addLore(
                        "&fPrevent an item from being destroyer",
                        "&fdue to a failed Enchantment Book.",
                        "&ePlace scroll on item to apply"
                )
                .colorize()
                .build();

        super.nbtItem = new NBTItem(itemStack);
        super.applyID();
    }
}
