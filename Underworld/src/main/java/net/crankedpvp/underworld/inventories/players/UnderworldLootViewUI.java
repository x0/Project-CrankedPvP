package net.crankedpvp.underworld.inventories.players;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import lombok.Getter;
import net.crankedpvp.crankedutils.utils.GuiUtil;
import net.crankedpvp.crankedutils.utils.RomanNumeral;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.loottable.LootTableAPI;
import net.crankedpvp.loottable.struct.LootTableType;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class UnderworldLootViewUI {

    private final Player player;

    @Getter
    private final Gui underworldLootUI;

    public UnderworldLootViewUI(Player player, int tier) {
        this.player = player;
        this.underworldLootUI = GuiUtil.setupGui("Underworld Loot Tier: " + RomanNumeral.convertToRoman(tier), false);
        this.underworldLootUI.setDefaultClickAction(event -> event.setCancelled(true));
        for(ItemStack itemStack : LootTableAPI.getAllLootFromLootTable(LootTableType.valueOf("UNDERWORLD_TIER_" + tier))) {
            this.underworldLootUI.addItem(new GuiItem(itemStack, event -> {
                if(event.getWhoClicked().hasPermission("cranked.admin")) {
                    event.getWhoClicked().getInventory().addItem(event.getCurrentItem());
                }
            }));
        }

        this.underworldLootUI.setItem(6, 5, new GuiItem(this.createExitItem(), event -> {
            this.player.closeInventory();
            UnderworldLootUI underworldLootUI = new UnderworldLootUI(this.player);
            underworldLootUI.getUnderworldLootUI().open(this.player);
        }));
    }

    private ItemStack createExitItem() {
        return (new ItemBuilder(Material.REDSTONE, "&cExit Menu")).colorize().build();
    }
}
