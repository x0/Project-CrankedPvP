package net.crankedpvp.lootfilter;

import net.crankedpvp.crankedcore.CrankedCore;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.PlayerUtils;
import net.crankedpvp.crankedutils.utils.TitleUtils;
import net.crankedpvp.lootfilter.data.LootFilterData;
import net.crankedpvp.lootfilter.struct.LootTable;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class LootFilterAPI {
    public static void giveLootTableItem(Player player, LootTable lootTable, ItemStack item) {
        LootFilterData lootFilterData = LootFilterPlugin.getInstance().getLootFilterManager().getLootFilterData(player.getUniqueId());
        if (lootFilterData.isFiltered(lootTable, item)) {
            if (CrankedCore.getInstance().getCrankedUserManager().getCrankedUser(player.getUniqueId()).isLootTableMessageEnabled()) {
                player.sendMessage(CC.translate("&c&l(!)&c " + item.getItemMeta().getDisplayName() + " &chas been filtered out, type &7\"/lootfilter\"&c to edit your &l" + lootTable.getFancyName() + " Filter&c."));
            }
            return;
        }
        if (CrankedCore.getInstance().getCrankedUserManager().getCrankedUser(player.getUniqueId()).isLootTableMessageEnabled()) {
            player.sendMessage(CC.translate("&a&l(!)&a You have received " + item.getItemMeta().getDisplayName() + " &afrom the &l" + lootTable.getFancyName() + "&a. Type &7\"/lootfilter\"&a to edit your &l" + lootTable.getFancyName() + " Filter&a."));
        }
        PlayerUtils.giveOrDropProtectedItem(player, item, 60);
    }

    public static boolean isFiltered(Player player, LootTable lootTable, ItemStack item) {
        LootFilterData lootFilterData = LootFilterPlugin.getInstance().getLootFilterManager().getLootFilterData(player.getUniqueId());
        return lootFilterData.isFiltered(lootTable, item);
    }
}
