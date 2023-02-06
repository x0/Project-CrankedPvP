package net.crankedpvp.crankedenchants.struct.items;

import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedenchants.struct.NbtTags;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import java.util.concurrent.ThreadLocalRandom;

public class BlackScrollBuilder extends CustomItem {

    public BlackScrollBuilder(int percent) {
        super(NbtTags.BLACK_SCROLL_DATA_STRING);

        ItemStack itemStack = new ItemBuilder(Material.INK_SACK)
                .setName("&8» &c&lBlack Scroll&8 «")
                .addLore(
                        "&a" + percent + "% Success Rate",
                        "&c0% Destroy Rate",
                        "",
                        "&fIf this item succeeds, a random",
                        "&fenchant will be taken off. Otherwise,",
                        "&fit will be destroyed.",
                        "",
                        "&7&oPlace this on an item to use it."
                )
                .colorize()
                .build();

        NBTItem nbtItem = new NBTItem(itemStack);
        //nbtItem.setString("randomUUID", String.valueOf(UUID.randomUUID()));
        nbtItem.setInteger("scroll-percent", percent);
        super.nbtItem = nbtItem;
        super.applyID();
    }

    public BlackScrollBuilder() {
        this(ThreadLocalRandom.current().nextInt(1, 101));
    }

    public BlackScrollBuilder(ItemStack itemStack) {
        super(NbtTags.BLACK_SCROLL_DATA_STRING);
        this.nbtItem = new NBTItem(itemStack);
    }

    public int getPercent() {
        return this.nbtItem.getInteger("scroll-percent");
    }
}
