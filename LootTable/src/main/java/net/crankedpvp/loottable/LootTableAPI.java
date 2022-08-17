package net.crankedpvp.loottable;

import net.crankedpvp.loottable.struct.LootRarity;
import net.crankedpvp.loottable.struct.LootTableType;
import org.bukkit.inventory.ItemStack;

import java.util.concurrent.ThreadLocalRandom;

public class LootTableAPI {
    public static ItemStack giveRandomLootItem(LootTableType lootTableType) {
        int chance = ThreadLocalRandom.current().nextInt(100);
        for (LootRarity rarity : LootRarity.values()) {
            if (chance < rarity.getChance())
        }
        return null;
    }
}
