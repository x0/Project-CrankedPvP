package net.crankedpvp.loottable.guis;

import dev.triumphteam.gui.guis.GuiItem;
import dev.triumphteam.gui.guis.PaginatedGui;
import lombok.Getter;
import net.crankedpvp.loottable.data.LootTable;
import net.crankedpvp.loottable.struct.LootRarity;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.entity.Player;

@Getter
public class LootTableRarityGUI {
    private PaginatedGui rarityGUI;
    public LootTableRarityGUI(Player player, LootTable lootTable) {
        this.rarityGUI = new PaginatedGui(1, 9, lootTable.getLootTableType().getFancy() + " Rarities");
        rarityGUI.setDefaultClickAction(event -> event.setCancelled(true));

        for (LootRarity lootRarity : lootTable.getLootRarityMap().keySet()) {
            rarityGUI.addItem(new GuiItem(new ItemBuilder(Material.STAINED_GLASS_PANE, 1, lootRarity.getDyeColor().getData(), lootRarity.getColor() + "&l" + lootRarity.getFancy(), "&7Click to add loot to this rarity.").colorize().build(), event -> {
                LootTableEditGUI lootTableEditGUI = new LootTableEditGUI(lootTable, lootRarity);
                lootTableEditGUI.getLootEditGUI().open(player);
            }));
        }
    }
}
