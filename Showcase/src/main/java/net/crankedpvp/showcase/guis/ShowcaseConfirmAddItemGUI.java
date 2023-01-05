package net.crankedpvp.showcase.guis;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import lombok.Getter;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.showcase.ShowcasePlugin;
import net.crankedpvp.showcase.data.ShowcaseItem;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

@Getter
public class ShowcaseConfirmAddItemGUI {
    private Gui gui;
    public ShowcaseConfirmAddItemGUI(Player player, ItemStack item) {
        this.gui = new Gui(1, "Showcase Confirm");
        gui.setDefaultClickAction(event -> event.setCancelled(true));
        this.gui.setItem(0, new GuiItem(new ItemBuilder(Material.STAINED_GLASS_PANE, 1, DyeColor.LIME.getWoolData()).setName("&a&lConfirm").addLore("&7Click to confirm adding this item to your showcase").colorize().build(), event -> {
            ShowcasePlugin.getInstance().getShowcaseManager().getShowcasePlayer(player.getUniqueId()).addShowcaseItem(item.clone());
            player.getInventory().remove(item);
            ShowcaseGUI showcaseGUI = new ShowcaseGUI(player);
            showcaseGUI.getPaginatedGui().open(player);
        }));
        this.gui.setItem(4, new GuiItem(item));
        this.gui.setItem(8, new GuiItem(new ItemBuilder(Material.STAINED_GLASS_PANE, 1, DyeColor.RED.getWoolData()).setName("&c&lCancel").addLore("&7Click to cancel adding this item to your showcase").colorize().build(), event -> {
            ShowcaseGUI showcaseGUI = new ShowcaseGUI(player);
            showcaseGUI.getPaginatedGui().open(player);
        }));
    }
}
