package net.crankedpvp.crankedcore.guis;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import lombok.Getter;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.EconomyUtils;
import net.crankedpvp.crankedutils.utils.NumberUtils;
import net.crankedpvp.crankedutils.utils.PlayerUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.shop.ShopPlugin;
import net.crankedpvp.shop.handlers.ShopItem;
import net.crankedpvp.spawners.items.ItemSpawner;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

@Getter
public class SpawnerShopGUI {
    private Gui spawnerGUI;
    private int amount;

    public SpawnerShopGUI(int amount) {
        this.amount = amount;
        this.spawnerGUI = new Gui(1, "Spawner Shop (" + amount + ")");
        this.spawnerGUI.setDefaultClickAction(event -> event.setCancelled(true));
        for (ShopItem shopItem : ShopPlugin.getShopHandler().getItems("Spawnershop")) {
            this.spawnerGUI.addItem(getSpawnerGuiItem(shopItem));
        }
    }

    private GuiItem getSpawnerGuiItem(ShopItem shopItem) {
        double totalPrice = shopItem.getBuyPrice() * amount;
        ItemStack spawner = ItemSpawner.getItem(EntityType.valueOf(shopItem.getSpawner()), amount);
        ItemStack item = new ItemBuilder(spawner.clone()).addLore("&aBuy Price").addLore("&a $" + NumberUtils.formatMoney(totalPrice)).colorize().build();
        return new GuiItem(item, event -> {
            Player player = (Player) event.getWhoClicked();
            if (EconomyUtils.hasBalance(player, totalPrice)) {
                PlayerUtils.giveOrDropProtectedItem(player, spawner.clone(), 60);
                EconomyUtils.withdrawBalance(player, totalPrice);
                player.sendMessage(CC.translate("&a&l- $" + NumberUtils.formatMoney(totalPrice)));
            } else {
                player.sendMessage(CC.translate("&c&l(!)&c You do not have enough money to buy this!"));
            }
        });
    }
}
