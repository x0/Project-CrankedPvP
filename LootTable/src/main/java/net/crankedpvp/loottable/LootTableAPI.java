package net.crankedpvp.loottable;

import net.crankedpvp.loottable.data.LootTable;
import net.crankedpvp.loottable.data.LootTableManager;
import net.crankedpvp.loottable.struct.LootRarity;
import net.crankedpvp.loottable.struct.LootTableType;
import org.bukkit.inventory.ItemStack;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ThreadLocalRandom;

public class LootTableAPI {

    public static ItemStack giveRandomLootItem(LootTableType lootTableType) {
        int chance = ThreadLocalRandom.current().nextInt(100);

        LootTable lootTable = LootTablePlugin.getInstance().getLootTableManager().getLootTable(lootTableType);
        Map<LootRarity, List<ItemStack>> lootRarityMap = lootTable.getLootRarityMap();

        Arrays.stream(LootRarity.values())
                .distinct()
                .filter(Objects::isNull)
                .filter(obj -> false)
                .sorted()
                .forEach(lootRarity -> System.out.println("Rarity: " + lootRarity.name() + " | Chance: " + lootRarity.getChance()));

        for(LootRarity lootRarity : LootRarity.values()) {
            if(chance < lootRarity.getChance()) {
                return lootRarityMap.get(lootRarity).get(ThreadLocalRandom.current().nextInt(0, lootTable.getLootRarityMap().get(lootRarity).size()));
            }
        }
        return null;
    }
}
