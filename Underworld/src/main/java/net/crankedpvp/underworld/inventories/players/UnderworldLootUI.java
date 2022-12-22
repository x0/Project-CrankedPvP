package net.crankedpvp.underworld.inventories.players;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import lombok.Getter;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.loottable.struct.LootTableType;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.Arrays;

public class UnderworldLootUI {

    private final Player player;

    @Getter
    private final Gui underworldLootUI;

    public UnderworldLootUI(Player player) {
        this.player = player;
        this.underworldLootUI = new Gui(1, "Underworld Loot");
        this.underworldLootUI.setDefaultClickAction(event -> event.setCancelled(true));

        for(int i = 1; i < 7; i++) {
            this.addUnderworldLoot(i);
        }

        this.underworldLootUI.setItem(1, 9, new GuiItem(this.createExitItem(), event -> {
            this.player.closeInventory();
            UnderworldUI underworldUI = new UnderworldUI(this.player);
            underworldUI.getUnderworldInventory().open(this.player);
        }));

    }

    private void addUnderworldLoot(int i) {
        LootTableType lootTableType = LootTableType.valueOf("UNDERWORLD_TIER_" + i);
        ItemBuilder itemBuilder = new ItemBuilder(lootTableType.getMaterial());
        itemBuilder.setName(lootTableType.getColor() + "Underworld Tier " + i);
        itemBuilder.setLore(Arrays.asList(
                "&7Click to view all of the loot for",
                "&7the tier " + i + " underworld loot"
        ));
        this.underworldLootUI.addItem(new GuiItem(itemBuilder.colorize().build(), event -> {
            this.player.closeInventory();
            UnderworldLootViewUI underworldLootViewUI = new UnderworldLootViewUI(this.player, i);
            underworldLootViewUI.getUnderworldLootUI().open(this.player);
        }));
    }


    private ItemStack createExitItem() {
        return (new ItemBuilder(Material.REDSTONE, "&cExit Menu")).colorize().build();
    }
}
