package net.crankedpvp.xpshop.inventory;

import dev.triumphteam.gui.guis.GuiItem;
import dev.triumphteam.gui.guis.PaginatedGui;
import lombok.Getter;
import net.crankedpvp.crankedutils.utils.GuiUtil;
import net.crankedpvp.crankedutils.utils.LuckpermUtils;
import net.crankedpvp.crankedutils.utils.NumberUtils;
import net.crankedpvp.crankedutils.utils.XPUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.xpshop.XPShopPlugin;
import net.crankedpvp.xpshop.language.Language;
import net.crankedpvp.xpshop.struct.XPShopManager;
import net.crankedpvp.xpshop.utils.ConfigManager;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

@Getter
public class XPShopInventory {

    private final Player player;
    private final PaginatedGui xpShopGui;

    private final XPShopManager xpShopManager = XPShopPlugin.getInstance().getXpShopManager();
    private final ConfigManager configManager = XPShopPlugin.getInstance().getConfigManager();


    public XPShopInventory(Player player) {
        this.player = player;
        this.xpShopGui = new PaginatedGui(6, 28, "XP Shop Menu");
        this.xpShopGui.setDefaultClickAction(event -> event.setCancelled(true));
        this.xpShopGui.getFiller().fillBorder(new GuiItem(createFillerItem()));
        this.xpShopGui.setItem(6, 5, new GuiItem(createUserInfoItem()));

        this.xpShopGui.updateItem(6, 5, new GuiItem(createUserInfoItem()));

        this.xpShopGui.setItem(6, 1, new GuiItem(GuiUtil.createPreviousItem(), event -> {
            this.xpShopGui.previous();
        }));
        this.xpShopGui.setItem(6, 9, new GuiItem(GuiUtil.createNextItem(), event -> {
            this.xpShopGui.next();
        }));



        List<Map.Entry<ItemStack, Integer>> entries =  new ArrayList<>(xpShopManager.getShopItems().entrySet());
        entries.sort(Comparator.comparing((itemStackIntegerEntry -> itemStackIntegerEntry.getKey().getType())));

        for (Map.Entry<ItemStack, Integer> entry : entries) {
            float price = entry.getValue();
            ItemStack item = entry.getKey();
            this.xpShopGui.addItem(new GuiItem(createXpShopItem(item.clone(), price), event -> {
                XPShopPlugin.getInstance().getXpShopManager().purchaseItem(player, item, price);
                this.xpShopGui.updateItem(6, 5, new GuiItem(createUserInfoItem()));
            }));
        }
    }

    public ItemStack createXpShopItem(ItemStack itemStack, double price) {
        double discountedPrice;

        if (LuckpermUtils.getRanks(this.player).contains("satan")) {
            int discountPercent = this.configManager.getAbstractConfig(ConfigManager.ConfigFile.SETTINGS).getConfig().getInt("satan-discount");
            discountedPrice = price - (price * discountPercent / 100);
        } else {
            discountedPrice = 0;
        }

        String loreLine = discountedPrice == 0 ? Language.PRICE_LINE.getMessage(str -> str.replace("{price}", NumberUtils.formatMoney(price))) : Language.DISCOUNTED_PRICE_LINE.getMessage(str -> str.replace("{price}", NumberUtils.formatMoney(price)).replace("{discounted-price}", NumberUtils.formatMoney(discountedPrice)));

        return new ItemBuilder(itemStack.clone())
                .addLore("")
                .addLore(loreLine)
                .colorize()
                .build();
    }

    public ItemStack createUserInfoItem() {
        return new ItemBuilder(Material.EXP_BOTTLE)
                .setName("&a&l"+this.player.getName() + "'s EXP Info")
                .addLore("")
                .addLore("&2&lPlayer Info")
                .addLore("&a&l * &fExperience&7: &a" + NumberUtils.formatMoney(XPUtils.getTotalExperience(this.player)) + " &2EXP")
                .colorize()
                .build();
    }


    public ItemStack createFillerItem() {
        return new ItemBuilder(new ItemStack(Material.STAINED_GLASS_PANE, 1, DyeColor.GRAY.getData())).setName("&7").colorize().build();
    }
}
