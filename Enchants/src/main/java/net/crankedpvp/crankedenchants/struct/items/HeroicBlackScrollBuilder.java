package net.crankedpvp.crankedenchants.struct.items;

import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedenchants.struct.NbtTags;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import java.util.concurrent.ThreadLocalRandom;

public class HeroicBlackScrollBuilder extends CustomItem {

    public HeroicBlackScrollBuilder(int percent) {
        super(NbtTags.HEROIC_BLACK_SCROLL_DATA_STRING);

        ItemStack itemStack = new ItemBuilder(Material.INK_SACK)
                .setName("&d&lHeroic Black Scroll")
                .addLore(
                        "&7Removes a random enchantment",
                        "&7from an item and converts",
                        "&7it into a &d"+ percent + "%&7 success book.",
                        "&fPlace scroll onto an item to extract."
                )
                .colorize()
                .build();

        NBTItem nbtItem = new NBTItem(itemStack);
        //nbtItem.setString("randomUUID", String.valueOf(UUID.randomUUID()));
        nbtItem.setInteger("scroll-percent", percent);
        super.nbtItem = nbtItem;
        super.applyID();
    }

    public HeroicBlackScrollBuilder() {
        this(ThreadLocalRandom.current().nextInt(1, 101));
    }

    public HeroicBlackScrollBuilder(ItemStack itemStack) {
        super(NbtTags.HEROIC_BLACK_SCROLL_DATA_STRING);
        this.nbtItem = new NBTItem(itemStack);
    }

    public int getPercent() {
        return this.nbtItem.getInteger("scroll-percent");
    }
}