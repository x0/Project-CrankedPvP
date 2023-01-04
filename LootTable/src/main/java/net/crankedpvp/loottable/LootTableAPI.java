package net.crankedpvp.loottable;

import net.crankedpvp.crankedutils.utils.RandomUtils;
import net.crankedpvp.loottable.data.LootTable;
import net.crankedpvp.loottable.data.LootTableManager;

import net.crankedpvp.loottable.struct.LootTableType;
import org.bukkit.inventory.ItemStack;

import java.util.*;
import java.util.concurrent.ThreadLocalRandom;

public class LootTableAPI {

    private static LootTableManager lootTableManager = LootTablePlugin.getInstance().getLootTableManager();

    public static ItemStack getRandomLootItem(LootTableType lootTableType) {
        LootTable lootTable = lootTableManager.getLootTable(lootTableType);
        return RandomUtils.getRandomItem(lootTable.getLootMap());
    }

    public static List<ItemStack> getAllLootFromLootTable(LootTableType type) {
        LootTable lootTable = lootTableManager.getLootTable(type);
        return new ArrayList<>(lootTable.getLootMap().keySet());

    }



}
