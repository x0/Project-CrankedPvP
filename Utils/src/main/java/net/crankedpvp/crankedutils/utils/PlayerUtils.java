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
    public static void giveLootTableItem(Player player, LootTable lootTable, ItemStack item) {
        LootFilterData lootFilterData = LootFilterPlugin.getInstance().getLootFilterManager().getLootFilterData(player.getUniqueId());
        if (lootFilterData.isFiltered(lootTable, item)) {
            player.sendMessage(CC.translate("&c&l(!)&c " + item.getItemMeta().getDisplayName() + " &chas been filtered out, type &7\"/lootfilter\"&c to edit your &l" + lootTable.getFancyName() + " Filter&c."));
            return;
        }
        player.sendMessage(CC.translate("&a&l(!)&a You have received " + item.getItemMeta().getDisplayName() + " &afrom the &l" + lootTable.getFancyName() + "&a. Type &7\"/lootfilter\"&a to edit your &l" + lootTable.getFancyName() + " Filter&a."));
        giveOrDropProtectedItem(player, item, 60);
    }

    public static boolean isFiltered(Player player, LootTable lootTable, ItemStack item) {
        LootFilterData lootFilterData = LootFilterPlugin.getInstance().getLootFilterManager().getLootFilterData(player.getUniqueId());
        return lootFilterData.isFiltered(lootTable, item);
    }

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
