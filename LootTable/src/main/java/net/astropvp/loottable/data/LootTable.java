package net.astropvp.loottable.data;


import lombok.Getter;
import net.astropvp.loottable.struct.LootRarity;
import net.astropvp.loottable.struct.LootTableType;
import net.crankedpvp.storageutils.utils.KeyToSave;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Getter
public class LootTable implements KeyToSave {
    private final Map<LootRarity, List<ItemStack>> lootRarityMap;
    private LootTableType lootTableType;

    public LootTable(LootTableType lootTableType) {
        this.lootTableType = lootTableType;
        this.lootRarityMap = new HashMap<>();
    }

    public void addItem(LootRarity lootRarity, ItemStack item) {
        if (!lootRarityMap.containsKey(lootRarity)) {
            lootRarityMap.put(lootRarity, new ArrayList<>());
        }
        lootRarityMap.get(lootRarity).add(item);
    }

    @Override
    public String getKey() {
        return lootTableType.name();
    }

    @Override
    public void setKey(String key) {
        this.lootTableType = LootTableType.valueOf(key);
    }
}
