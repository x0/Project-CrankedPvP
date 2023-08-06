package net.crankedpvp.crankedenchants.struct.items;

import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedenchants.struct.NbtTags;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import java.util.concurrent.ThreadLocalRandom;

public class OmniBlackScrollBuilder extends CustomItem {

    public OmniBlackScrollBuilder(int percent) {
        super(NbtTags.OMNI_BLACK_SCROLL_DATA_STRING);

        ItemStack itemStack = new ItemBuilder(Material.INK_SACK)
                .setName("&3&lOmni &f&lBlack Scroll")
                .addLore(
                        "&7Removes an enchantment of choice",
                        "&7from an item and converts",
                        "&7it into a &f" + percent + "%&7 success book.",
                        "&fPlace scroll onto an item to extract."
                )
                .colorize()
                .build();

        NBTItem nbtItem = new NBTItem(itemStack);
        nbtItem.setInteger("scroll-percent", percent);
        super.nbtItem = nbtItem;
        super.applyID();
    }

    public OmniBlackScrollBuilder() {
        this(ThreadLocalRandom.current().nextInt(1, 101));
    }

    public OmniBlackScrollBuilder(ItemStack itemStack) {
        super(NbtTags.OMNI_BLACK_SCROLL_DATA_STRING);
        this.nbtItem = new NBTItem(itemStack);
    }

    public int getPercent() {
        return this.nbtItem.getInteger("scroll-percent");
    }
}
