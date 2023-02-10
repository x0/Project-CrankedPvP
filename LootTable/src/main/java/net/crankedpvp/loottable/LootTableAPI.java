package net.crankedpvp.loottable;

import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.RandomUtils;
import net.crankedpvp.loottable.data.LootTable;
import net.crankedpvp.loottable.data.LootTableManager;
import net.crankedpvp.loottable.struct.LootTableType;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class LootTableAPI {

    private static LootTableManager lootTableManager = LootTablePlugin.getInstance().getLootTableManager();

    public static ItemStack getRandomLootItem(LootTableType lootTableType) {
        LootTable lootTable = lootTableManager.getLootTable(lootTableType);
        if (lootTable.getLootMap().isEmpty()) {
            Bukkit.getConsoleSender().sendMessage(CC.translate("&c[LootTableAPI] LootTable " + lootTableType.getFancy() + " is empty, cannot get item, returned grass instead."));
            return new ItemStack(Material.GRASS);
        }
        return RandomUtils.getRandomItem(lootTable.getLootMap());
    }

    public static List<ItemStack> getAllLootFromLootTable(LootTableType type) {
        LootTable lootTable = lootTableManager.getLootTable(type);
        Set<ItemStack> loot  = lootTable.getLootMap().keySet();
        return loot.stream().sorted(Comparator.comparing(ItemStack::getType)).collect(Collectors.toList());

    }



}
