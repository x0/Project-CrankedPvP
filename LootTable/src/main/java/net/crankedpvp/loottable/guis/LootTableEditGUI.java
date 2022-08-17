package net.crankedpvp.loottable.guis;

import dev.triumphteam.gui.guis.GuiItem;
import dev.triumphteam.gui.guis.PaginatedGui;
import lombok.Getter;
import net.crankedpvp.loottable.LootTablePlugin;
import net.crankedpvp.loottable.data.LootTable;
import net.crankedpvp.loottable.struct.LootRarity;
import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

@Getter
public class LootTableEditGUI {
    private PaginatedGui lootEditGUI;

    public LootTableEditGUI(LootTable lootTable, LootRarity lootRarity) {
        this.lootEditGUI = new PaginatedGui(6, 54, lootTable.getLootTableType().getFancy() + " - " + lootRarity.getFancy());
        lootEditGUI.setDefaultClickAction(event -> {
            if (event.getClickedInventory() == event.getWhoClicked().getOpenInventory().getBottomInventory()) {
                if (event.getCurrentItem() == null) return;
                if (event.getCurrentItem().getType() == Material.AIR) return;
                event.getWhoClicked().sendMessage(CC.translate("&a&l(!)&a Added " + event.getCurrentItem().getItemMeta().getDisplayName() + " to the " + lootTable.getLootTableType().getFancy() + " - " + lootRarity.getFancy()));
                lootEditGUI.addItem(new GuiItem(event.getCurrentItem().clone()));
                lootTable.addItem(lootRarity,event.getCurrentItem().clone());
            }
            event.setCancelled(true);
        });
        for (ItemStack item : LootTablePlugin.getInstance().getLootTableManager().getLootTable(lootTable.getLootTableType()).getLootRarityMap().get(lootRarity)) {
            lootEditGUI.addItem(new GuiItem(item, event -> event.setCancelled(true)));
        }
    }
}
