package net.crankedpvp.loottable.guis;

import dev.triumphteam.gui.guis.GuiItem;
import dev.triumphteam.gui.guis.PaginatedGui;
import lombok.Getter;
import net.crankedpvp.loottable.LootTablePlugin;
import net.crankedpvp.loottable.struct.LootTableType;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.entity.Player;

@Getter

public class LootTableMainGUI {
    private PaginatedGui mainGUI;

    public LootTableMainGUI(Player player) {
        this.mainGUI = new PaginatedGui(3, 27, "Loottable Menu");
        mainGUI.setDefaultClickAction(event -> event.setCancelled(true));
        for (LootTableType tableType : LootTableType.values()) {
            mainGUI.addItem(new GuiItem(new ItemBuilder(tableType.getMaterial(), tableType.getColor() + "&l" + tableType.getFancy(), "&7Click to open this loottable.").colorize().build(), event -> {
                LootTableRarityGUI lootTableRarityGUI = new LootTableRarityGUI(player, LootTablePlugin.getInstance().getLootTableManager().getLootTable(tableType));
                lootTableRarityGUI.getRarityGUI().open(player);
            }));
        }
    }
}
