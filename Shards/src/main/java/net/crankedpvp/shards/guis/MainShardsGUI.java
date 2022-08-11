package net.crankedpvp.shards.guis;

import com.earth2me.essentials.utils.DateUtil;
import dev.triumphteam.gui.guis.GuiItem;
import dev.triumphteam.gui.guis.PaginatedGui;
import lombok.Getter;
import net.crankedpvp.crankedutils.utils.StringUtils;
import net.crankedpvp.crankedutils.utils.TimeUtils;
import net.crankedpvp.shards.ShardsPlugin;
import net.crankedpvp.shards.managers.ShardsManager;
import net.crankedpvp.shards.data.ShardsUser;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.NumberUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.crankedutils.utils.items.SkullUtils;
import net.crankedpvp.shards.struct.ShardTransaction;
import org.bukkit.Bukkit;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.Arrays;
import java.util.UUID;

@Getter
public class MainShardsGUI {
    private PaginatedGui shardsGUI;

    public MainShardsGUI(Player player) {
        this.shardsGUI = new PaginatedGui(6, 54, "Shards Menu");
        this.shardsGUI.setDefaultClickAction(event -> event.setCancelled(true));
        this.shardsGUI.getFiller().fillBorder(new GuiItem(createFillerItem()));
        this.shardsGUI.setItem(6, 5, new GuiItem(createUserInfoItem(player.getUniqueId())));
        this.shardsGUI.setItem(3, 3, new GuiItem(createShopItem(player.getUniqueId()), event -> {
            ShardsShopGUI shardsShopGUI = new ShardsShopGUI(player);
            shardsShopGUI.getShardsGUI().open(player);
        }));
        this.shardsGUI.setItem(3, 7, new GuiItem(createRecentTransactions()));
        Bukkit.getScheduler().scheduleSyncRepeatingTask(ShardsPlugin.getInstance(), ()-> {
            this.shardsGUI.updateItem(3, 7, new GuiItem(createRecentTransactions()));
        }, 20L, 20L);
        Bukkit.getScheduler().scheduleSyncRepeatingTask(ShardsPlugin.getInstance(), ()-> {
            this.shardsGUI.updateItem(6, 5, new GuiItem(createUserInfoItem(player.getUniqueId())));
        }, 20L, 20L);
    }

    public ItemStack createUserInfoItem(UUID uuid) {
        ShardsManager shardsManager = ShardsPlugin.getInstance().getShardsManager();
        ShardsUser shardsUser = shardsManager.getShardsUser(uuid);
        Player player = Bukkit.getPlayer(uuid);
        return new ItemBuilder(SkullUtils.getSkullFromPlayer(Bukkit.getPlayer(uuid)))
                .setName("&b&l"+player.getName() + "'s Shards Info")
                .addLore("")
                .addLore("&3&lPlayer Info")
                .addLore("&b&l * &fBalance&7: &3♦&b" + NumberUtils.formatMoney(shardsUser.getBalance()))
                .addLore("&b&l * &fSpent&7: &3♦&b" + NumberUtils.formatMoney(shardsUser.getSpent()))
                .addLore("&b&l * &fTransactions&7: &e" + NumberUtils.formatNum(shardsUser.getTransactions().size()))
                .addLore("")
                .addLore("&3&lServer Info")
                .addLore("&b&l * &fValue&7: &2$&a" + NumberUtils.formatMoney(shardsManager.getValue()))
                .addLore("&b&l * &fTotal Shards&7: &3♦&b" + NumberUtils.formatMoney(shardsManager.getTotalShards()))
                .addLore("&b&l * &fRichest Player&7: &d" + shardsManager.getRichestPlayer().getOfflinePlayer().getName() + " &8➥ &3♦&b" + shardsManager.getRichestPlayer().getBalance())
                .colorize()
                .build();
    }

    public ItemStack createRecentTransactions() {
        ShardsManager shardsManager = ShardsPlugin.getInstance().getShardsManager();
        ItemBuilder builder = new ItemBuilder(Material.PAPER, "&b&lRecent Transactions").addLore("&7This will show the 10 most recent transactions.").addLore("").colorize();
        for (ShardTransaction transaction : shardsManager.getRecentTransactionsList()) {
            builder.addLore("&b&l * &f" + Bukkit.getOfflinePlayer(transaction.getBuyer()).getName() + "&7 purchased " +  (transaction.getItem().getItemMeta().getDisplayName() == null ? StringUtils.getProperCase(transaction.getItem().getType().name()) : transaction.getItem().getItemMeta().getDisplayName()) + "&7 for &3♦&b" + NumberUtils.formatMoney(transaction.getPrice()) +"&7. &8(&f" +  TimeUtils.formatSeconds(((System.currentTimeMillis() - transaction.getTime())/1000)) + " ago&8)");
        }

        return builder.colorize().build();
    }



    public ItemStack createPreviousItem() {
        return new ItemBuilder(Material.ARROW, CC.translate("&c<- Previous Page"), "&7Right-Click&7 to go to the previous page.").colorize().build();
    }
    public ItemStack createNextItem() {
        return new ItemBuilder(Material.ARROW, CC.translate("&aNext Page ->"), "&7Right-Click&7 to go to the next page.").colorize().build();

    }
    public ItemStack createFillerItem() {
        return new ItemBuilder(new ItemStack(Material.STAINED_GLASS_PANE, 1, DyeColor.GRAY.getData())).setName("&7").colorize().build();
    }

    public ItemStack createShopItem(UUID uuid) {
        ShardsManager shardsManager = ShardsPlugin.getInstance().getShardsManager();
        ShardsUser shardsUser = shardsManager.getShardsUser(uuid);
        return new ItemBuilder(Material.CHEST, "&b&lShards ItemShop", Arrays.asList("&7Click here to open the shards", "&7itemshop and purchase goodies", "&7using the shards you earned.", "", "&bPurchaseable Items: &f" + ShardsPlugin.getInstance().getShardsShopManager().getPurchaseAbleItemsAmount(shardsUser.getBalance()))
        ).colorize().build();
    }
}
