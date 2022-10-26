package net.crankedpvp.cratekeys.items;



import de.tr7zw.nbtapi.NBTCompound;
import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.cratekeys.enums.CrateKeyType;

import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public class CrateKeyItem {
    public static ItemStack getItem(CrateKeyType type) {
        if (type == null)
            return null;
        ItemBuilder item = new ItemBuilder(Material.TRIPWIRE_HOOK);
        item.setName(type.getPrefixedName());
        item.addLoreLine(CC.translate("&7Right-Click on a " + type.getPrefix() +type.getName() + " &7Crate to open."));
        item.addLoreLine("");
        item.addLoreLine(CC.translate(type.getPrefix() + CC.Bold +"(!) " + type.getPrefix() + "Type &f/warp crates " + type.getPrefix() + " to open this crate key."));
        ItemStack built = item.build();
        NBTItem wrapper = new NBTItem(built);
        NBTCompound tag = wrapper.getOrCreateCompound("cosmicData");
        tag.setString("crate_type", type.name());
        if (type.name().contains("MUTATED")) {
            tag.setString("tintColor", "-10237440");
        }
        return new ItemBuilder(wrapper.getItem()).setGlowing().build();
    }

    public static CrateKeyType getCrateType(ItemStack item) {
        if (item == null || item.getType() == Material.AIR)
            return null;
        NBTItem wrapper = new NBTItem(item);
        if (!wrapper.hasKey("cosmicData"))
            return null;
        NBTCompound tag = wrapper.getOrCreateCompound("cosmicData");
        if (!tag.hasKey("crate_type"))
            return null;
        return CrateKeyType.valueOf(tag.getString("crate_type"));
    }

}
