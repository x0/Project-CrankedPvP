package net.crankedpvp.voyages.inventories;

import dev.triumphteam.gui.components.GuiAction;
import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import lombok.Getter;
import net.crankedpvp.crankedutils.utils.InventoryUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.voyages.struct.voyage.Voyage;
import net.kyori.adventure.text.Component;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

import java.util.List;

public class SelectLootUI {

    private final Voyage voyage;
    @Getter
    private final Gui selectLootUI;
    private final List<ItemStack> loot;

    private final static ItemStack GREEN_WOOL = new ItemBuilder(Material.WOOL, "&a&lCONTINUE", "")
            .colorize()
            .setColor(DyeColor.GREEN)
            .build();

    private final static ItemStack RED_WOOL = new ItemBuilder(Material.WOOL, "&c&lLEAVE", "")
            .colorize()
            .setColor(DyeColor.RED)
            .build();

    public SelectLootUI(Voyage voyage) {
        this.voyage = voyage;
        this.loot = this.voyage.getLoot();
        this.selectLootUI = Gui.gui()
                .disableAllInteractions()
                .title(Component.text("Voyage Loot"))
                .rows(3)
                .create();

        this.selectLootUI.setItem(0, new GuiItem(RED_WOOL, this.getRedWoolAction()));

        this.selectLootUI.setItem(1, new GuiItem(RED_WOOL, this.getRedWoolAction()));
        this.selectLootUI.setItem(9, new GuiItem(RED_WOOL, this.getRedWoolAction()));
        this.selectLootUI.setItem(10, new GuiItem(RED_WOOL, this.getRedWoolAction()));
        this.selectLootUI.setItem(18, new GuiItem(RED_WOOL, this.getRedWoolAction()));
        this.selectLootUI.setItem(19, new GuiItem(RED_WOOL, this.getRedWoolAction()));

        this.selectLootUI.setItem(7, new GuiItem(GREEN_WOOL, this.getGreenWoolAction()));
        this.selectLootUI.setItem(8, new GuiItem(GREEN_WOOL, this.getGreenWoolAction()));
        this.selectLootUI.setItem(16, new GuiItem(GREEN_WOOL, this.getGreenWoolAction()));
        this.selectLootUI.setItem(17, new GuiItem(GREEN_WOOL, this.getGreenWoolAction()));
        this.selectLootUI.setItem(25, new GuiItem(GREEN_WOOL, this.getGreenWoolAction()));
        this.selectLootUI.setItem(26, new GuiItem(GREEN_WOOL, this.getGreenWoolAction()));

        this.selectLootUI.setItem(12, new GuiItem(this.loot.get(0)));
        this.selectLootUI.setItem(13, new GuiItem(this.loot.get(1)));
        this.selectLootUI.setItem(14, new GuiItem(this.loot.get(2)));
    }

    private GuiAction<InventoryClickEvent> getRedWoolAction() {
        return event -> {
            this.voyage.leaveVoyage((Player) event.getWhoClicked());
            InventoryUtils.giveItemToPlayer(((Player) event.getWhoClicked()), this.loot);
        };
    }

    private GuiAction<InventoryClickEvent> getGreenWoolAction() {
        return event -> {
            event.getWhoClicked().closeInventory();
        };
    }
}
