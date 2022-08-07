package net.crankedpvp.revive.inventories;

import dev.triumphteam.gui.guis.GuiItem;
import dev.triumphteam.gui.guis.PaginatedGui;
import lombok.Getter;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.revive.CrankedRevivePlugin;
import net.crankedpvp.revive.data.ReviveLog;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

@Getter
public class RevivePreviewGUI {
    private PaginatedGui revivePreviewGUI;

    public RevivePreviewGUI(ReviveLog reviveLog) {
        this.revivePreviewGUI = new PaginatedGui(6, 54, "Revive Items Preview");
        this.revivePreviewGUI.setDefaultClickAction(event -> event.setCancelled(true));

        for (ItemStack item : reviveLog.getItems()) {
            this.revivePreviewGUI.addItem(new GuiItem(item));
        }

        this.revivePreviewGUI.getFiller().fillBottom(new GuiItem(createFillerItem()));

        revivePreviewGUI.setItem(6, 1, new GuiItem(createPreviousItem(), event -> {
            ReviveGUI reviveGUI = new ReviveGUI(CrankedRevivePlugin.getInstance().getReviveManager().getReviveUser(reviveLog.getUuid()));
            reviveGUI.getReviveGUI().open(event.getWhoClicked());
            event.setCancelled(true);
        }));


    }

    public ItemStack createPreviousItem() {
        return new ItemBuilder(Material.ARROW, CC.translate("&c<- Go Back"), "&7Right-Click&7 to go back.").colorize().build();
    }

    public ItemStack createFillerItem() {
        return new ItemBuilder(new ItemStack(Material.STAINED_GLASS_PANE, 1, DyeColor.GRAY.getData())).setName("&7").colorize().build();
    }
}