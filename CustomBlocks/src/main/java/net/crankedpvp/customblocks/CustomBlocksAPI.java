package net.crankedpvp.customblocks;


import de.tr7zw.nbtapi.NBTCompound;
import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.customblocks.data.CustomBlockManager;
import net.crankedpvp.customblocks.struct.CustomBlock;
import net.crankedpvp.customblocks.struct.CustomBlockType;
import net.crankedpvp.customblocks.utils.ChunkUtil;
import net.crankedpvp.crankedutils.utils.LocationUtils;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import net.crankedpvp.storageutils.utils.LocationDeserializer;
import net.crankedpvp.storageutils.utils.LocationSerializer;
import org.bukkit.Location;
import org.bukkit.inventory.ItemStack;

public class CustomBlocksAPI {
    private static CustomBlockManager customBlockManager = CustomBlocks.getInstance().getCustomBlockManager();
    public static boolean isCustomBlockItem(ItemStack itemStack) {
        if (ItemUtils.isAirOrNull(itemStack)) return false;
        NBTItem nbtItem = new NBTItem(itemStack);
        return nbtItem.hasKey("cosmicType") && nbtItem.getString("cosmicType").equals("custom_block");
    }

    public static int getLevelFromItem(ItemStack itemStack) {
        if (isCustomBlockItem(itemStack)) {
            NBTItem nbtItem = new NBTItem(itemStack);
            NBTCompound cosmicData = nbtItem.getOrCreateCompound("cosmicData");
            NBTCompound customBlockData = cosmicData.getOrCreateCompound("customBlockData");
            return customBlockData.getInteger("level");
        }
        return 1;
    }

    public static CustomBlockType getTypeFromItem(ItemStack itemStack) {
        if (isCustomBlockItem(itemStack)) {
            NBTItem nbtItem = new NBTItem(itemStack);
            NBTCompound cosmicData = nbtItem.getOrCreateCompound("cosmicData");
            NBTCompound customBlockData = cosmicData.getOrCreateCompound("customBlockData");
            return CustomBlockType.valueOf(customBlockData.getString("type"));
        }
        return null;
    }

    public static CustomBlock getCustomBlockData(Location location) {
        if (isCustomBlock(location)) {
            return customBlockManager.getCustomBlockData(location);
        }
        return null;
    }

    public static boolean isCustomBlock(Location location) {
        return customBlockManager.containsKey(LocationSerializer.serialize(location));
    }

    public static boolean chunkContainsCustomBlock(Location location, CustomBlockType type) {
        for (String key : customBlockManager.getCacheKeys()) {
            Location loc = LocationDeserializer.deserialize(key);
            CustomBlock data = customBlockManager.getCustomBlockData(loc);
            if (ChunkUtil.isLocationAInSameChunkAsLocationB(loc, location) && type == data.getType()) {
                return true;
            }
        }
        return false;
    }

}
