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
                .setName("&c&lTransmog Scroll")
                .addLore(
                        "&7Organizes enchants by &e&nrarity&7 on item",
                        "&7and adds the &dlore &bcount&7 to name.",
                        "",
                        "&e&oPlace scroll on item to apply."
                )
                .colorize()
                .build();

        super.nbtItem = new NBTItem(itemStack);
        super.applyID();
    }
}