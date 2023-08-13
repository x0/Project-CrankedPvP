package net.crankedpvp.shards.guis;

import dev.triumphteam.gui.guis.GuiItem;
import dev.triumphteam.gui.guis.PaginatedGui;
import lombok.Getter;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.LuckpermUtils;
import net.crankedpvp.crankedutils.utils.NumberUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.crankedutils.utils.items.SkullUtils;
import net.crankedpvp.shards.ShardsPlugin;
import net.crankedpvp.shards.data.ShardsUser;
import net.crankedpvp.shards.language.Language;
import net.crankedpvp.shards.managers.ShardsManager;
import net.crankedpvp.shards.utils.ConfigManager;
import org.bukkit.Bukkit;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

@Getter
public class ShardsShopGUI {
    private final PaginatedGui shardsGUI;

    private final ShardsManager shardsManager = ShardsPlugin.getInstance().getShardsManager();
    private final Player player;
    private final ConfigManager configManager;


    public ShardsShopGUI(Player player) {
        this.player = player;
        this.configManager = ShardsPlugin.getInstance().getConfigManager();
        ShardsUser shardsUser = shardsManager.getShardsUser(player.getUniqueId());
        this.shardsGUI = new PaginatedGui(6, 54, "Shards Shop Menu");
        this.shardsGUI.setDefaultClickAction(event -> event.setCancelled(true));
        this.shardsGUI.getFiller().fillBorder(new GuiItem(createFillerItem()));
        this.shardsGUI.setItem(6, 5, new GuiItem(createUserInfoItem(shardsUser)));
        this.shardsGUI.setItem(6, 1, new GuiItem(createPreviousItem(), event -> {
            MainShardsGUI mainShardsGUI = new MainShardsGUI(player);
            mainShardsGUI.getShardsGUI().open(player);
        }));
            this.shardsGUI.updateItem(6, 5, new GuiItem(createUserInfoItem(shardsUser)));

        List<Map.Entry<ItemStack, Double>> entries =  new ArrayList<>(ShardsPlugin.getInstance().getShardsShopManager().getShopItems().entrySet());
        entries.sort(Comparator.comparing((itemStackIntegerEntry -> itemStackIntegerEntry.getKey().getType().name())));
        for (Map.Entry<ItemStack, Double> entry : entries) {
            double price = entry.getValue();
            ItemStack item = entry.getKey();
            this.shardsGUI.addItem(new GuiItem(createXpShopItem(item.clone(), price), event -> {
                ShardsPlugin.getInstance().getShardsManager().purchaseItem(player, item, price);
                this.shardsGUI.updateItem(6, 5, new GuiItem(createUserInfoItem(shardsUser)));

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

    public ItemStack createUserInfoItem(ShardsUser shardsUser) {
        return new ItemBuilder(SkullUtils.getSkullFromPlayer(Bukkit.getPlayer(shardsUser.getOfflinePlayer().getUniqueId())))
                .setName("&b&l"+shardsUser.getOfflinePlayer().getName() + "'s Shards Info")
                .addLore("")
                .addLore("&3&lPlayer Info")
                .addLore("&b&l * &fBalance&7: &3♦&b" + NumberUtils.formatMoney(shardsUser.getBalance()))
                .addLore("&b&l * &fSpent&7: &3♦&b" + NumberUtils.formatMoney(shardsUser.getSpent()))
                .addLore("&b&l * &fTransactions&7: &e" + NumberUtils.formatNum(shardsUser.getTransactions().size()))
                .addLore("")
                .addLore("&3&lServer Info")
                .addLore("&b&l * &fTotal Shards&7: &3♦&b" + NumberUtils.formatMoney(shardsManager.getTotalShards()))
                .addLore("&b&l * &fRichest Player&7: &d" + shardsManager.getRichestPlayer().getOfflinePlayer().getName() + " &8➥ &3♦&b" + shardsManager.getRichestPlayer().getBalance())
                .colorize()
                .build();
    }

    public ItemStack createPreviousItem() {
        return new ItemBuilder(Material.ARROW, CC.translate("&c<- Go Back"), "&7Right-Click&7 to go to the previous page.").colorize().build();
    }

    public ItemStack createNextItem() {
        return new ItemBuilder(Material.ARROW, CC.translate("&aNext Page ->"), "&7Right-Click&7 to go to the next page.").colorize().build();

    }

    public ItemStack createFillerItem() {
        return new ItemBuilder(new ItemStack(Material.STAINED_GLASS_PANE, 1, DyeColor.GRAY.getData())).setName("&7").colorize().build();
    }
}
