package net.crankedpvp.crankedutils.utils;

import net.crankedpvp.lootfilter.LootFilterPlugin;
import net.crankedpvp.lootfilter.data.LootFilterData;
import net.crankedpvp.lootfilter.struct.LootTable;
import net.crankedpvp.crankedutils.CrankedUtils;
import org.bukkit.entity.Item;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.metadata.FixedMetadataValue;

public class PlayerUtils {

    public static void giveOrDropProtectedItem(Player player, ItemStack item, int protectionTimer) {
        if (player.getInventory().firstEmpty() != -1) {
            player.getInventory().addItem(item);
            return;
        }
        Item itemEntity = player.getWorld().dropItem(player.getLocation(), item);
        itemEntity.setMetadata("protectedItem", new FixedMetadataValue(CrankedUtils.getInstance(), protectionTimer == -1 ? (long) protectionTimer : System.currentTimeMillis() + (protectionTimer * 1000L)));
        itemEntity.setMetadata("protectedOwner", new FixedMetadataValue(CrankedUtils.getInstance(), player.getUniqueId().toString()));
    }
}
