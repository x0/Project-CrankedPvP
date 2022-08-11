package net.crankedpvp.shards.guis;

import dev.triumphteam.gui.guis.GuiItem;
import dev.triumphteam.gui.guis.PaginatedGui;
import lombok.Getter;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.NumberUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.crankedutils.utils.items.SkullUtils;
import net.crankedpvp.shards.ShardsPlugin;
import net.crankedpvp.shards.data.ShardsUser;
import net.crankedpvp.shards.managers.ShardsManager;
import org.bukkit.Bukkit;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.Arrays;
import java.util.Map;
import java.util.UUID;

@Getter
public class ShardsShopGUI {
    private PaginatedGui shardsGUI;

    private ShardsManager shardsManager = ShardsPlugin.getInstance().getShardsManager();


    public ShardsShopGUI(Player player) {
        ShardsUser shardsUser = shardsManager.getShardsUser(player.getUniqueId());
        this.shardsGUI = new PaginatedGui(6, 54, "Shards Shop Menu");
        this.shardsGUI.setDefaultClickAction(event -> event.setCancelled(true));
        this.shardsGUI.getFiller().fillBorder(new GuiItem(createFillerItem()));
        this.shardsGUI.setItem(6, 5, new GuiItem(createUserInfoItem(shardsUser)));
        this.shardsGUI.setItem(6, 1, new GuiItem(createPreviousItem(), event -> {
            MainShardsGUI mainShardsGUI = new MainShardsGUI(player);
            mainShardsGUI.getShardsGUI().open(player);
        }));
        Bukkit.getScheduler().scheduleSyncRepeatingTask(ShardsPlugin.getInstance(), () -> {
            this.shardsGUI.updateItem(6, 5, new GuiItem(createUserInfoItem(shardsUser)));
        }, 20L, 20L);

        for (Map.Entry<ItemStack, Double> entry : ShardsPlugin.getInstance().getShardsShopManager().getShopItems().entrySet()) {
            double price = entry.getValue();
            ItemStack item = entry.getKey();
            this.shardsGUI.addItem(new GuiItem(new ItemBuilder(item.clone()).addLore("").addLore("&b&l* &fPrice: &3♦&b" + price).colorize().build(), event -> {
                ShardsPlugin.getInstance().getShardsManager().purchaseItem(player.getUniqueId(), item, price);
            }));
        }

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
                .addLore("&b&l * &fValue&7: &2$&a" + NumberUtils.formatMoney(shardsManager.getValue()))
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
