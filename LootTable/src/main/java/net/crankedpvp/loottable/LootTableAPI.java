package net.crankedpvp.loottable;

import net.crankedpvp.loottable.data.LootTable;
import net.crankedpvp.loottable.data.LootTableManager;
import net.crankedpvp.loottable.struct.LootRarity;
import net.crankedpvp.loottable.struct.LootTableType;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

public class LootTableAPI {

    private static final LootTableManager lootTableManager = LootTablePlugin.getInstance().getLootTableManager();

    public static ItemStack getRandomLootItem(LootTableType lootTableType) {
        double chance = ThreadLocalRandom.current().nextDouble(LootRarity.COMMON.getChance());
        LootTable lootTable = LootTablePlugin.getInstance().getLootTableManager().getLootTable(lootTableType);
        for(LootRarity lootRarity : LootRarity.getReversed()) {
            if(chance <= lootRarity.getChance()) {
                Random rand = new Random();
                if (lootTable.getLootRarityMap().get(lootRarity).isEmpty()) continue;
                List<ItemStack> items = lootTable.getLootRarityMap().get(lootRarity);
                return items.get(rand.nextInt(items.size()));
            }
        }
        Random rand = new Random();
        List<ItemStack> commonItems = lootTable.getLootRarityMap().get(LootRarity.COMMON);
        return commonItems.get(rand.nextInt(commonItems.size() - 1));
    }

    public static List<ItemStack> getAllLootFromLootTable(LootTableType type) {
        List<ItemStack> items = new ArrayList<>();
        for (List<ItemStack> itemStackList : lootTableManager.getLootTable(type).getLootRarityMap().values()) {
            items.addAll(itemStackList);
        }
        items.sort(Comparator.comparing(itemStack -> itemStack.getType().name()));
        return items;

    }


}
