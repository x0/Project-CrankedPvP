package net.crankedpvp.loottable.data;


import lombok.Getter;
import net.crankedpvp.loottable.struct.LootTableType;
import net.crankedpvp.storageutils.utils.KeyToSave;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Getter
public class LootTable implements KeyToSave {
    private Map<ItemStack, Double> lootMap;
    private String lootTableType;

    public LootTable(LootTableType lootTableType) {
        this.lootTableType = lootTableType.name();
        this.lootMap = new HashMap<>();
    }

    public void addItem(double chance, ItemStack item) {
        lootMap.put(item, chance);
    }

    public void removeItem(ItemStack item) {
        lootMap.remove(item);
    }


    @Override
    public String getKey() {
        return lootTableType;
    }

    @Override
    public void setKey(String key) {
        this.lootTableType = key;
    }
}
