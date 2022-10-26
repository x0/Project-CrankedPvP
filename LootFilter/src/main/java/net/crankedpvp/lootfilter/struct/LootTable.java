package net.crankedpvp.lootfilter.struct;

import lombok.Getter;
import net.crankedpvp.lootboxes.CrankedLootboxes;
import net.crankedpvp.lootboxes.struct.Reward;
import net.crankedpvp.loottable.LootTableAPI;
import net.crankedpvp.loottable.struct.LootTableType;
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
    SLOT_BOT(
            "&b&lSlotBot",
            LootTableAPI.getLootSortedByRarity(LootTableType.SLOTBOT),
            Material.PAPER,
            "&b"
    ),
    ENVOY(
            "&e&lEnvoy",
            LootTableAPI.getLootSortedByRarity(LootTableType.ENVOY),
            Material.CHEST,
            "&e"
    ),
    COMMON_KEY(
            "&7&lCommon Key",
            LootTableAPI.getLootSortedByRarity(LootTableType.COMMON_KEY),
            Material.TRIPWIRE_HOOK,
            "&7"
    ),
    RARE_KEY(
            "&b&lRare Key",
            LootTableAPI.getLootSortedByRarity(LootTableType.RARE_KEY),
            Material.TRIPWIRE_HOOK,
            "&b"
    ),
    LEGENDARY_KEY(
            "&6&lLegendary Key",
            LootTableAPI.getLootSortedByRarity(LootTableType.LEGENDARY_KEY),
            Material.TRIPWIRE_HOOK,
            "&6"
    ),
    MYTHIC_KEY(
            "&e&lMythic Key",
            LootTableAPI.getLootSortedByRarity(LootTableType.MYTHIC_KEY),
            Material.TRIPWIRE_HOOK,
            "&e"
    ),
    SEASON_KEY(
            "&6&lSeason Key",
            LootTableAPI.getLootSortedByRarity(LootTableType.SEASON_KEY),
            Material.TRIPWIRE_HOOK,
            "&6"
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
