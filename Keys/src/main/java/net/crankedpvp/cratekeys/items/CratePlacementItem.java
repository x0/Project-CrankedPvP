package net.crankedpvp.cratekeys.items;


import de.tr7zw.nbtapi.NBTCompound;
import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.cratekeys.enums.CrateType;
import net.minecraft.server.v1_8_R3.NBTBase;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
public class CratePlacementItem {
    public static ItemStack getItem(CrateType type) {
        if (type == null)
            return null;
        ItemBuilder item = new ItemBuilder(Material.CHEST);
        item.setName(String.valueOf(type.getPrefixedName()) + " Crate");
        item.addLoreLine(String.valueOf(CC.Gray) + "Right-Click to place crate.");
        ItemStack built = item.build();
        NBTItem wrapper = new NBTItem(built);
        NBTCompound tag = wrapper.getOrCreateCompound("cosmicData");
        tag.setString("crate_place_type", type.name());
        return wrapper.getItem();
    }

    public static CrateType getCrateType(ItemStack item) {
        if (item == null || item.getType() == Material.AIR)
            return null;
        NBTItem wrapper = new NBTItem(item);
        if (!wrapper.hasKey("cosmicData"))
            return null;
        NBTCompound tag =  wrapper.getOrCreateCompound("cosmicData");;
        if (!tag.hasKey("crate_place_type"))
            return null;
        return CrateType.valueOf(tag.getString("crate_place_type"));
    }
}
