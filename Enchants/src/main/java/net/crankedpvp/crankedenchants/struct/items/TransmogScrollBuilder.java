package net.crankedpvp.crankedenchants.struct.items;

import net.crankedpvp.crankedenchants.struct.NbtTags;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import de.tr7zw.nbtapi.NBTItem;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public class TransmogScrollBuilder  extends CustomItem {

    public TransmogScrollBuilder() {
        super(NbtTags.TRANSMOG_SCROLL_DATA_STRING);

        ItemStack itemStack = new ItemBuilder(Material.PAPER)
                .setName("&8» &b&lTransmog Scroll&8 «")
                .addLore(
                        "",
                        "&fThis scroll will rearrange the",
                        "&forder of the applied enchants",
                        "&fby their rarity.",
                        "",
                        "&7&oPlace this on an item to use it."
                )
                .colorize()
                .build();

        super.nbtItem = new NBTItem(itemStack);
        super.applyID();
    }
}