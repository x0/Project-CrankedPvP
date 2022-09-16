package net.crankedpvp.collectors.collector;

import de.tr7zw.nbtapi.NBTItem;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public class CollectorUtils {
    private CollectorUtils() { }

    public static ItemStack createCollector(int amount) {
        ItemStack itemStack = new ItemBuilder(Material.BEACON, amount, (short) 0,
                ("&b&lChunk Collector"),

                ("&7This collector will automatically generate"),
                ("&7money in the same chunk as it's placed in"),("&7based on the spawners placed in this chunk."))
                        .colorize().build();
        NBTItem nbtItem = new NBTItem(itemStack);
        nbtItem.setString("crankedCustomItem", "chunkCollector");
        return nbtItem.getItem();
    }
    public static boolean isCollector(ItemStack itemStack) {
        if (itemStack == null || itemStack.getType() == Material.AIR) return false;
        if (itemStack.getType() != Material.BEACON) return false;
        NBTItem nbtItem = new NBTItem(itemStack);
        if (!nbtItem.hasKey("crankedCustomItem")) return false;
        return nbtItem.getString("crankedCustomItem").equalsIgnoreCase("chunkCollector");
    }
}