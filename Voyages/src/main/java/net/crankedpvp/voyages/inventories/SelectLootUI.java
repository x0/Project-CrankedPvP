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
            .setColor(DyeColor.GREEN)
            .build();

    private final static ItemStack RED_WOOL = new ItemBuilder(Material.WOOL, "&c&lLEAVE", "")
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

/*        this.selectLootUI.setItem(0, 0, new GuiItem(RED_WOOL, this.getRedWoolAction()));
        this.selectLootUI.setItem(0, 1, new GuiItem(RED_WOOL, this.getRedWoolAction()));
        this.selectLootUI.setItem(1, 0, new GuiItem(RED_WOOL, this.getRedWoolAction()));
        this.selectLootUI.setItem(1, 1, new GuiItem(RED_WOOL, this.getRedWoolAction()));
        this.selectLootUI.setItem(2, 1, new GuiItem(RED_WOOL, this.getRedWoolAction()));
        this.selectLootUI.setItem(2, 2, new GuiItem(RED_WOOL, this.getRedWoolAction()));

        this.selectLootUI.setItem(0, 7, new GuiItem(GREEN_WOOL, this.getGreenWoolAction()));
        this.selectLootUI.setItem(0, 8, new GuiItem(GREEN_WOOL, this.getGreenWoolAction()));
        this.selectLootUI.setItem(1, 7, new GuiItem(GREEN_WOOL, this.getGreenWoolAction()));
        this.selectLootUI.setItem(1, 8, new GuiItem(GREEN_WOOL, this.getGreenWoolAction()));
        this.selectLootUI.setItem(2, 7, new GuiItem(GREEN_WOOL, this.getGreenWoolAction()));
        this.selectLootUI.setItem(2, 8, new GuiItem(GREEN_WOOL, this.getGreenWoolAction()));*/

/*        this.selectLootUI.setItem(0, 3, new GuiItem(this.loot.get(0)));
        this.selectLootUI.setItem(0, 4, new GuiItem(this.loot.get(1)));
        this.selectLootUI.setItem(0, 5, new GuiItem(this.loot.get(2)));*/
    }

    private GuiAction<InventoryClickEvent> getGreenWoolAction() {
        return event -> {
            this.voyage.leaveVoyage((Player) event.getWhoClicked());
            InventoryUtils.giveItemToPlayer(((Player) event.getWhoClicked()), this.loot);
        };
    }

    private GuiAction<InventoryClickEvent> getRedWoolAction() {
        return event -> {
            event.getWhoClicked().closeInventory();
        };
    }
}
