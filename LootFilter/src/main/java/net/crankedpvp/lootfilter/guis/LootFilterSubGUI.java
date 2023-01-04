package net.crankedpvp.lootfilter.guis;

import dev.triumphteam.gui.guis.GuiItem;
import dev.triumphteam.gui.guis.PaginatedGui;
import lombok.Getter;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.lootfilter.LootFilterPlugin;
import net.crankedpvp.lootfilter.data.LootFilterData;
import net.crankedpvp.loottable.LootTableAPI;
import net.crankedpvp.loottable.struct.LootTableType;
import org.bukkit.Bukkit;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.UUID;

@Getter
public class LootFilterSubGUI {
    private final PaginatedGui lootFilterSubGUI;

    public LootFilterSubGUI(UUID uuid, LootTableType lootTable) {
        this.lootFilterSubGUI = new PaginatedGui(6, 54, lootTable.getFancy() + " Filter");
        this.lootFilterSubGUI.setDefaultClickAction(event -> event.setCancelled(true));

        LootFilterData data = LootFilterPlugin.getInstance().getLootFilterManager().getLootFilterData(uuid);
        for (ItemStack item : LootTableAPI.getAllLootFromLootTable(lootTable)) {
            if (data.isFiltered(lootTable, item)) {
                lootFilterSubGUI.addItem(new GuiItem(createFilteredItem(item), event -> {
                    data.filterItem(lootTable, item);
                    LootFilterSubGUI lootFilterSubGUI = new LootFilterSubGUI(uuid, lootTable);
                    lootFilterSubGUI.getLootFilterSubGUI().open(Bukkit.getPlayer(uuid));
                }));
            } else {
                lootFilterSubGUI.addItem(new GuiItem(item, event -> {
                    data.filterItem(lootTable, item);
                    LootFilterSubGUI lootFilterSubGUI = new LootFilterSubGUI(uuid, lootTable);
                    lootFilterSubGUI.getLootFilterSubGUI().open(Bukkit.getPlayer(uuid));
                }));
            }

        }

        this.lootFilterSubGUI.setItem(6, 9, new GuiItem(createBackItem(), event -> {
            new LootFilterMainGUI(uuid).getLootFilterMainGUI().open(Bukkit.getPlayer(uuid));
        }));
    }

    public ItemStack createFilteredItem(ItemStack filterItem) {
        ItemStack item = new ItemStack(Material.STAINED_GLASS_PANE, 1, DyeColor.WHITE.getData());
        ItemMeta meta = filterItem.getItemMeta().clone();
        ItemMeta newMeta = item.getItemMeta();
        newMeta.setDisplayName(meta.getDisplayName());
        newMeta.setLore(meta.getLore());
        item.setItemMeta(newMeta);
        ItemBuilder itemBuilder = new ItemBuilder(item);
        itemBuilder.setGlowing();
        return itemBuilder.build();
    }

    private ItemStack createBackItem() {
        return new ItemBuilder(Material.ARROW, CC.translate("&cGo back"), CC.translate("&7Click to go back to the main menu")).build();
    }
}
