package net.crankedpvp.xpshop.inventory;

import dev.triumphteam.gui.guis.GuiItem;
import dev.triumphteam.gui.guis.PaginatedGui;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.NumberUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.crankedutils.utils.items.SkullUtils;
import net.crankedpvp.xpshop.XPShopPlugin;
import net.crankedpvp.xpshop.struct.XPShopManager;
import org.bukkit.Bukkit;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.Map;

public class XPShopInventory {

    private final Player player;
    private final PaginatedGui shardsGUI;

    private final XPShopManager shardsManager = XPShopPlugin.getInstance().getXpShopManager();


    public XPShopInventory(Player player) {
        this.player = player;
        this.shardsGUI = new PaginatedGui(6, 54, "XP Shop Menu");
        this.shardsGUI.setDefaultClickAction(event -> event.setCancelled(true));
        this.shardsGUI.getFiller().fillBorder(new GuiItem(createFillerItem()));
        this.shardsGUI.setItem(6, 5, new GuiItem(createUserInfoItem()));

        this.shardsGUI.updateItem(6, 5, new GuiItem(createUserInfoItem()));

        for (Map.Entry<ItemStack, Float> entry : XPShopPlugin.getInstance().getXpShopManager().getShopItems().entrySet()) {
            float price = entry.getValue();
            ItemStack item = entry.getKey();
            this.shardsGUI.addItem(new GuiItem(new ItemBuilder(item.clone()).addLore("").addLore("&a&l* &fPrice: &2EXP&b" + price).colorize().build(), event -> {
                XPShopPlugin.getInstance().getXpShopManager().purchaseItem(player, item, price);
                this.shardsGUI.updateItem(6, 5, new GuiItem(createUserInfoItem()));

            }));
        }

    }

    public ItemStack createUserInfoItem() {
        return new ItemBuilder(SkullUtils.getSkullFromPlayer(Bukkit.getPlayer(this.player.getUniqueId())))
                .setName("&a&l"+this.player.getName() + "'s EXP Info")
                .addLore("")
                .addLore("&3&lPlayer Info")
                .addLore("&a&l * &fBalance&7: &a" + NumberUtils.formatMoney(this.player.getExp()) + " &2EXP")
                .colorize()
                .build();
    }

    public ItemStack createNextItem() {
        return new ItemBuilder(Material.ARROW, CC.translate("&aNext Page ->"), "&7Right-Click&7 to go to the next page.").colorize().build();

    }

    public ItemStack createFillerItem() {
        return new ItemBuilder(new ItemStack(Material.STAINED_GLASS_PANE, 1, DyeColor.GRAY.getData())).setName("&7").colorize().build();
    }
}
