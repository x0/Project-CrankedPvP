package net.crankedpvp.crankedenchants.struct.items;

import net.crankedpvp.crankedenchants.struct.NbtTags;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import de.tr7zw.nbtapi.NBTItem;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public class SoulPearlBuilder extends CustomItem {

    public SoulPearlBuilder() {
        super(NbtTags.SOUL_PEARL_DATA_STRING);

        ItemStack itemStack = new ItemBuilder(Material.ENDER_PEARL)
                .setName("&5&lSoul Pearl")
                .addLore(
                        "&dA rare /dungeon trinket that",
                        "&dfunctions like a normal enderpearl,",
                        "&dbut costs souls instead of being,",
                        "&dconsumed on use.",
                        "",
                        "&5&nsoul Cost:&d 5/pearl"
                )
                .colorize()
                .build();

        super.nbtItem = new NBTItem(itemStack);
        super.applyID();
    }
}
