package net.crankedpvp.showcase.guis;

import dev.triumphteam.gui.guis.GuiItem;
import dev.triumphteam.gui.guis.PaginatedGui;
import lombok.Getter;
import net.crankedpvp.crankedutils.utils.TimeUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.showcase.ShowcasePlugin;
import net.crankedpvp.showcase.data.ShowcaseItem;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.ItemStack;

import java.text.SimpleDateFormat;
import java.util.Date;

@Getter
public class ShowcaseGUI {
    private PaginatedGui paginatedGui;
    private Player player;
    private final SimpleDateFormat format = new SimpleDateFormat("MMMM dd, yyyy");
    private static final ItemStack PREV_PAGE_ITEM = new ItemBuilder(Material.ARROW, "&c<- Previous Page", "&7Right-Click&7 to go to the previous page.").colorize().build();
    private static final ItemStack NEXT_PAGE_ITEM = new ItemBuilder(Material.ARROW, "&aNext Page ->", "&7Right-Click&7 to go to the next page.").colorize().build();
    public ShowcaseGUI(Player player) {
        this.player = player;
        this.paginatedGui = new PaginatedGui(6, 54, player.getName() + "'s Showcase");
        this.paginatedGui.getFiller().fillBottom(new GuiItem(new ItemBuilder(Material.STAINED_GLASS_PANE, 1, DyeColor.BLACK.getWoolData()).setName("&7").colorize().build()));
        this.paginatedGui.setDefaultClickAction(event -> {
            if (event.getClickedInventory().getType() == InventoryType.PLAYER && event.getWhoClicked().getUniqueId().equals(player.getUniqueId())) {
                event.setCancelled(true);
                ShowcaseConfirmAddItemGUI showcaseConfirmAddItemGUI = new ShowcaseConfirmAddItemGUI((Player) event.getWhoClicked(),event.getCurrentItem().clone());
                showcaseConfirmAddItemGUI.getGui().open(event.getWhoClicked());
            } else {
                event.setCancelled(true);
            }
        });
        this.paginatedGui.setItem(6, 1, new GuiItem(PREV_PAGE_ITEM, event -> this.paginatedGui.previous()));
        this.paginatedGui.setItem(6, 9, new GuiItem(NEXT_PAGE_ITEM, event -> this.paginatedGui.next()));

        for (ShowcaseItem showcaseItem : ShowcasePlugin.getInstance().getShowcaseManager().getShowcasePlayer(player.getUniqueId()).getShowcaseItems()) {
            this.getPaginatedGui().addItem(getShowcaseGuiItem(showcaseItem));
        }
    }

    public GuiItem getShowcaseGuiItem(ShowcaseItem showcaseItem) {
        return new GuiItem(new ItemBuilder(showcaseItem.getItem().clone()).addLore("").addLore("&c&l" + format.format(new Date(showcaseItem.getTime()))).colorize().build(), event -> {
            if (event.isRightClick() && event.getWhoClicked().getUniqueId().equals(player.getUniqueId())) {
                ShowcaseConfirmDeleteItemGUI showcaseConfirmDeleteItemGUI = new ShowcaseConfirmDeleteItemGUI((Player) event.getWhoClicked(), showcaseItem);
                showcaseConfirmDeleteItemGUI.getGui().open(event.getWhoClicked());
            }
        });
    }
}
