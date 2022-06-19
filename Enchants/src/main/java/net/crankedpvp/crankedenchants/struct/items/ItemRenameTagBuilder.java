package net.crankedpvp.crankedenchants.struct.items;

import net.crankedpvp.crankedenchants.struct.NbtTags;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import de.tr7zw.nbtapi.NBTItem;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public class ItemRenameTagBuilder extends CustomItem {

    public ItemRenameTagBuilder() {
        super(NbtTags.RENAME_TAG_DATA_STRING);

        ItemStack itemStack = new ItemBuilder(Material.NAME_TAG)
                .setName("&6&lItem NameTag")
                .addLore(
                        "&7Rename and customize your equipment"
                )
                .colorize()
                .build();

        super.nbtItem = new NBTItem(itemStack);
        super.applyID();
    }
}
