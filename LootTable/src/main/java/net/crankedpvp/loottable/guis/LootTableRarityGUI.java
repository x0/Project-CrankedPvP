package net.crankedpvp.loottable.guis;

import dev.triumphteam.gui.guis.GuiItem;
import dev.triumphteam.gui.guis.PaginatedGui;
import lombok.Getter;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.loottable.data.LootTable;
import net.crankedpvp.loottable.struct.LootRarity;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@Getter
public class LootTableRarityGUI {
    private PaginatedGui rarityGUI;
    public LootTableRarityGUI(Player player, LootTable lootTable) {
        this.rarityGUI = new PaginatedGui(3, 18, lootTable.getLootTableType().getFancy() + " Rarities");
        rarityGUI.setDefaultClickAction(event -> event.setCancelled(true));
        this.rarityGUI.setItem(3, 1, new GuiItem(createPreviousItem(), event -> {
            LootTableMainGUI mainGUI = new LootTableMainGUI((Player) event.getWhoClicked());
            mainGUI.getMainGUI().open(((Player) event.getWhoClicked()).getPlayer());
        }));

        for (LootRarity lootRarity : LootRarity.values()) {
            rarityGUI.addItem(new GuiItem(new ItemBuilder(Material.STAINED_GLASS_PANE, 1, lootRarity.getDyeColor().getData(), lootRarity.getColor() + "&l" + lootRarity.getFancy(), "&7Click to add loot to this rarity.").colorize().build(), event -> {
                LootTableEditGUI lootTableEditGUI = new LootTableEditGUI(lootTable, lootRarity);
                lootTableEditGUI.getLootEditGUI().open(player);
            }));
        }
    }

    public ItemStack createPreviousItem() {
        return new ItemBuilder(Material.ARROW, CC.translate("&c<- Go Back"), "&7Right-Click&7 to go back.").colorize().build();
    }
}
