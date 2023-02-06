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
                .setName("&8» &a&lWhite Scroll&8 «")
                .addLore(
                        "",
                        "&fIf an enchantment rune or scroll fails to",
                        "&fapply onto an item, this will prevent",
                        "&fthe item from being destroyed.",
                        "",
                        "&7&oPlace this on an item to use it."
                )
                .colorize()
                .build();

        super.nbtItem = new NBTItem(itemStack);
        super.applyID();
    }
}
