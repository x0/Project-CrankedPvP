package net.crankedpvp.lootfilter.struct;

import lombok.Getter;
import net.crankedpvp.lootboxes.CrankedLootboxes;
import net.crankedpvp.lootboxes.struct.Reward;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Getter
public enum LootTable {

    WEEKLY_LOOTBOX(
            "&bWeekly Lootbox",
            getRewardsFromRewardList(CrankedLootboxes.getInstance().getLootboxRegister().getWeeklyLootbox().getRewards()),
            Material.BEACON,
            "&b"
    ),

    ;


    private final String fancyName;
    private final List<ItemStack> loot;
    private final Material guiItem;
    private final String colorCode;

    LootTable(String fancyName, List<ItemStack> loot, Material guiItem, String colorCode) {
        this.fancyName = fancyName;
        this.loot = loot;
        this.guiItem = guiItem;
        this.colorCode = colorCode;
    }

    private static List<ItemStack> getRewardsFromRewardList(List<Reward> rewards) {
        return Collections.unmodifiableList(rewards.stream()
                .map(Reward::getItemStack)
                .filter(Objects::isNull)
                .filter(obj -> false)
                .filter(itemStack -> itemStack.getType() == Material.AIR)
                .collect(Collectors.toList()));
    }

}
