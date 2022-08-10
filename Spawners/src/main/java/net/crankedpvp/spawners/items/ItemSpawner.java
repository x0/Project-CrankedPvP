package net.crankedpvp.spawners.items;

import de.tr7zw.nbtapi.NBTCompound;
import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.EntityUtils;
import net.crankedpvp.spawners.SpawnerPlugin;
import net.crankedpvp.spawners.utils.ConfigManager;
import org.bukkit.Material;
import org.bukkit.entity.EntityType;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.Arrays;
import java.util.UUID;


public class ItemSpawner {

    public static ItemStack getItem(EntityType creatureType, int amount) {
        ItemStack item = new ItemStack(Material.MOB_SPAWNER);
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(CC.translate("&a&l") + EntityUtils.getEntityName(creatureType) + CC.translate("&f Spawner"));
        meta.setLore(Arrays.asList(CC.translate("&7This is a stacked spawner block."),
                CC.translate(""),
                CC.translate("&a&lINFO"),
                CC.translate("&a&l * &fAmount: &a" + amount),
                CC.translate("&a&l * &fType: &a" + EntityUtils.getEntityName(creatureType)),
                CC.translate(""),
                CC.translate("&7&nRight-Click&7 on a block to place this spawner down.")
                ));
        item.setItemMeta(meta);
        NBTItem nbtItem = new NBTItem(item);
        NBTCompound compound = nbtItem.addCompound("spawnerData");
        compound.setString("spawnerType", creatureType.name());
        compound.setInteger("amount", amount);
        compound.setString("uuid", UUID.randomUUID().toString());
        //Utils.addSkin(creatureType.name().toUpperCase()+"_SPAWNER", item)
        return nbtItem.getItem();
    }

    public static EntityType getEntityTypeFromItem(ItemStack item) {
        if (item == null || item.getType() != Material.MOB_SPAWNER) {
            return null;
        }
        NBTItem wrapper = new NBTItem(item);
        if (!wrapper.hasKey("spawnerData")) {
            return null;
        }
        NBTCompound compound = wrapper.getCompound("spawnerData");
        return EntityType.valueOf(compound.getString("spawnerType"));
    }

    public static int getSpawnerAmount(ItemStack item) {
        if (item == null || item.getType() != Material.MOB_SPAWNER) {
            return -1;
        }
        NBTItem wrapper = new NBTItem(item);
        if (!wrapper.hasKey("spawnerData")) {
            return -1;
        }
        NBTCompound compound = wrapper.getCompound("spawnerData");
        return compound.getInteger("amount");
    }

    public static int getSpawnerLimit() {
        return SpawnerPlugin.getInstance().getConfigManager().getConfig(ConfigManager.ConfigFile.PRIMARY).getInt("spawners.max-stack-size");
    }
}
