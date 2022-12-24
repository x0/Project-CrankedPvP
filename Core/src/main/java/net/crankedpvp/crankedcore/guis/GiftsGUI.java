package net.crankedpvp.crankedcore.guis;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import dev.triumphteam.gui.guis.PaginatedGui;
import lombok.Getter;
import net.crankedpvp.crankedcore.CrankedCore;
import net.crankedpvp.crankedcore.data.CrankedUser;
import net.crankedpvp.crankedcore.data.CrankedUserManager;
import net.crankedpvp.crankedcore.struct.gifts.Gift;
import net.crankedpvp.crankedutils.utils.InventoryUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.kyori.adventure.text.Component;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.List;

public class GiftsGUI {

    private static final GuiItem FILLER_ITEM = new GuiItem(new ItemBuilder(Material.STAINED_GLASS_PANE).setColor(DyeColor.GRAY).setName("").build());
    private static final ItemStack PREV_PAGE_ITEM = new ItemBuilder(Material.ARROW, "&c<- Previous Page", "&7Right-Click&7 to go to the previous page.").colorize().build();
    private static final ItemStack NEXT_PAGE_ITEM = new ItemBuilder(Material.ARROW, "&aNext Page ->", "&7Right-Click&7 to go to the next page.").colorize().build();

    @Getter
    private final PaginatedGui gui;

    public GiftsGUI(Player player) {
        CrankedUserManager crankedUserManager = CrankedCore.getInstance().getCrankedUserManager();
        CrankedUser crankedUser = crankedUserManager.getCrankedUser(player.getUniqueId());
        this.gui = Gui.paginated()
                .title(Component.text("Gifts"))
                .pageSize(28)
                .rows(6)
                .disableAllInteractions()
                .create();

        this.gui.getFiller().fillBorder(FILLER_ITEM);
        this.gui.setItem(6, 3, new GuiItem(PREV_PAGE_ITEM, event -> this.getGui().previous()));
        this.gui.setItem(6, 7, new GuiItem(NEXT_PAGE_ITEM, event -> this.getGui().next()));
        for (int i = 0; i < crankedUser.getGifts().size(); i++) {
            int finalI = i;
            this.gui.addItem(new GuiItem(crankedUser.getGifts().get(i).createGuiGiftItem(), event -> {
                InventoryUtils.giveItemToPlayer(player, crankedUser.getGifts().get(finalI).getItemStack());
                crankedUser.getGifts().remove(finalI);
                player.closeInventory();
            }));
        }
    }
}
