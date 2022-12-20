package net.crankedpvp.underworld.inventories.players;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import lombok.Getter;
import net.crankedpvp.crankedutils.utils.GuiUtil;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.loottable.struct.LootTableType;
import org.bukkit.entity.Player;

import java.util.Arrays;

public class UnderworldLootUI {

    private final Player player;

    @Getter
    private final Gui underworldLootUI;

    public UnderworldLootUI(Player player) {
        this.player = player;
        this.underworldLootUI = GuiUtil.setupGui("Underworld Loot", false);
        this.underworldLootUI.setDefaultClickAction(event -> event.setCancelled(true));

        for(int i = 1; i < 7; i++) {
            this.addUnderworldLoot(i);
        }
    }

    private void addUnderworldLoot(int i) {
        LootTableType lootTableType = LootTableType.valueOf("UNDERWORLD_TIER_" + i);
        ItemBuilder itemBuilder = new ItemBuilder(lootTableType.getMaterial());
        itemBuilder.setName(lootTableType.getColor() + "Underworld Tier " + i);
        itemBuilder.setLore(Arrays.asList(
                "&7Click to view all of the loot for",
                "&7the tier " + i + "underworld loot"
        ));
        this.underworldLootUI.addItem(new GuiItem(itemBuilder.colorize().build(), event -> {
        }));
    }
}
