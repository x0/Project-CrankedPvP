package net.crankedpvp.crankedenchants.struct.items;

import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedenchants.struct.NbtTags;
import org.bukkit.inventory.ItemStack;

public abstract class CustomItem {

    protected NBTItem nbtItem;
    protected final String id;

    public CustomItem(String id) {
        this.id = id;
    }

    protected void applyID() {
        this.nbtItem.setString(NbtTags.DATA_STRING, id);
    }

    public String getID() {
        return this.id;
    }

    public ItemStack build() {
        return this.nbtItem.getItem();
    }
}
