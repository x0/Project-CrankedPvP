package net.crankedpvp.gambling.mines.inventory;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.EconomyUtils;
import net.crankedpvp.crankedutils.utils.TitleUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.gambling.GamblingPlugin;
import net.crankedpvp.gambling.data.GambleUser;
import net.crankedpvp.gambling.mines.enums.DifficultyType;
import org.bukkit.Bukkit;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

public class MinesGameInventory {

    private static  final DecimalFormat moneyFormat = new DecimalFormat("#,###.00");

    private final GambleUser gambleUser;

    private int currentCashout = 0;

    private final Gui mineInventory;
    public Gui getUI() {
        return this.mineInventory;
    }


    public MinesGameInventory(Player player, DifficultyType difficultyType, double bet) {
        EconomyUtils.withdrawBalance(player, bet);
        this.gambleUser = GamblingPlugin.getInstance().getGambleManager().getGambleUser(player.getUniqueId());

        this.mineInventory = new Gui(6, "Mine Game: " + difficultyType.name());
        this.mineInventory.setCloseGuiAction(inventoryCloseEvent -> EconomyUtils.depositBalance(player, bet));
        this.mineInventory.setDefaultClickAction(event -> event.setCancelled(true));
        this.mineInventory.getFiller().fillBorder(new GuiItem(createFillerItem()));

        double amountOfBombs = difficultyType.getMines();

        ItemBuilder unknownBuilder = new ItemBuilder(Material.ENDER_CHEST, "&f&l???");
        ItemBuilder safeBuilder = new ItemBuilder(Material.STAINED_GLASS_PANE, 1, (short)5, "&a&lSAFE",
                "&7This tile was safe!").setGlowing();


        for(int i = 0; i < 45; i++) {
            this.mineInventory.addItem(new GuiItem(unknownBuilder.colorize().build(), event -> {
                double chance = amountOfBombs / 45;
                if(Math.random() < chance) {
                    EconomyUtils.withdrawBalance(player, bet);
                    this.gambleUser.addMinesLoss(bet);
                    player.closeInventory();
                    player.playSound(player.getLocation(), Sound.EXPLODE, 5.0F, 2.0F);
                    TitleUtils.sendTitle(player, CC.translate("&c&lBOOM!"), CC.translate("&7You clicked a mine!"), 1, 3, 1);
                } else {
                    currentCashout++;
                    event.setCurrentItem(safeBuilder.colorize().build());
                    setMiddleButton(player, bet, difficultyType);
                }
            }));
        }
        setMiddleButton(player, bet, difficultyType);
    }


    private void setMiddleButton(Player player, double bet, DifficultyType difficultyType) {
        ItemBuilder middleButton = new ItemBuilder(Material.DIAMOND, "&a&lCASHOUT",
                "&7Click this button to cashout");
        List<String> lore = new ArrayList<>();
        lore.add("&fBet: &a$" + moneyFormat.format(bet));
        lore.add("&fMultiplier: &a" + difficultyType.getTimes()[currentCashout] + "x");
        lore.add("&fCashout: &a$" + moneyFormat.format(bet * difficultyType.getTimes()[currentCashout]));
        middleButton.setLore(lore);
        middleButton.setGlowing();
        this.mineInventory.updateItem(1, 5, new GuiItem(middleButton.colorize().build(), event -> {
            double moneyGain = bet * difficultyType.getTimes()[currentCashout];
            EconomyUtils.depositBalance(player, moneyGain - bet);
            this.gambleUser.addMinesWin(moneyGain);
            player.closeInventory();
            player.playSound(player.getLocation(), Sound.SUCCESSFUL_HIT, 5.0F, 2.0F);
            TitleUtils.sendTitle(player, CC.translate("&a&lCASHOUT"), CC.translate("&7You cashed out for " + moneyFormat.format(moneyGain)), 1, 3, 1);
        }));
        player.updateInventory();
    }


    private ItemStack createFillerItem() {
        ItemStack item = new ItemStack(Material.STAINED_GLASS_PANE, 1, DyeColor.GRAY.getData());
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(CC.translate("&cCranked&fPvP"));
        item.setItemMeta(meta);
        return item;
    }
}
