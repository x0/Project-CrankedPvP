package net.crankedpvp.lootfilter.guis;

import dev.triumphteam.gui.guis.GuiItem;
import dev.triumphteam.gui.guis.PaginatedGui;
import lombok.Getter;
import net.crankedpvp.lootfilter.LootFilterPlugin;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.loottable.struct.LootTableType;
import org.bukkit.Bukkit;

import java.util.UUID;

@Getter
public class LootFilterMainGUI {
    private final PaginatedGui lootFilterMainGUI;

    public LootFilterMainGUI(UUID uuid) {
        this.lootFilterMainGUI = new PaginatedGui(3, 27, "Loot Filter Menu");
        this.lootFilterMainGUI.setDefaultClickAction(event -> event.setCancelled(true));
        for (LootTableType lootTable : LootTableType.values()) {
            lootFilterMainGUI.addItem(new GuiItem(new ItemBuilder(lootTable.getMaterial(), lootTable.getColor() + "&l" + lootTable.getFancy() + " Filter")
                    .addLoreLine("&7Click to edit this loot filter.")
                    .addLoreLine("")
                    .addLoreLine(lootTable.getColor() + "Filtered Items: &f" + LootFilterPlugin.getInstance().getLootFilterManager().getLootFilterData(uuid).getFilteredItemsAmount(lootTable))
                    .colorize()
                    .build(), event -> {
                LootFilterSubGUI lootFilterSubGUI = new LootFilterSubGUI(uuid, lootTable);
                lootFilterSubGUI.getLootFilterSubGUI().open(Bukkit.getPlayer(uuid));
            }));

        }
    }

}


