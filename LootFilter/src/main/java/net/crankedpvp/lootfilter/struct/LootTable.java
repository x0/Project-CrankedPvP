package net.crankedpvp.lootfilter.struct;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import java.util.List;

@AllArgsConstructor
@Getter
public enum LootTable {
    ;

    private final String fancyName;
    private final List<ItemStack> loot;
    private final Material guiItem;
    private final String colorCode;
}
