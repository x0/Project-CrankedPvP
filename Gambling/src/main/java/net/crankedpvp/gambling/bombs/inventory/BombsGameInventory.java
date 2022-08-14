package net.crankedpvp.gambling.bombs.inventory;

import dev.triumphteam.gui.components.GuiType;
import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.EconomyUtils;
import net.crankedpvp.crankedutils.utils.TitleUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.gambling.GamblingPlugin;
import net.crankedpvp.gambling.data.GambleUser;
import net.crankedpvp.gambling.bombs.enums.DifficultyType;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class BombsGameInventory {

    private GambleUser gambleUser;

    private Gui mineInventory;
    public Gui getUI() {
        return this.mineInventory;
    }


    public BombsGameInventory(Player player, DifficultyType difficultyType, double bet) {

        EconomyUtils.withdrawBalance(player, bet);

        this.gambleUser = GamblingPlugin.getInstance().getGambleManager().getGambleUser(player.getUniqueId());


        this.mineInventory = new Gui(GuiType.CHEST, difficultyType.name());
        this.mineInventory.setCloseGuiAction(inventoryCloseEvent -> EconomyUtils.depositBalance(player, bet));

        switch(difficultyType) {
            case EASY:
                openEasyMinesGame(player, bet);
                break;
            case MEDIUM:
                openMediumMinesGame(player, bet);
                break;
            case HARD:
                openHardMinesGame(player, bet);
                break;
        }

        this.mineInventory.setDefaultClickAction(event -> event.setCancelled(true));

    }

    private void openEasyMinesGame(Player player, double bet) {
        this.mineInventory = new Gui(GuiType.DISPENSER, "Easy Bomb Game");
        ItemBuilder unknownBuilder = new ItemBuilder(Material.ENDER_CHEST, "&f&l???");
        for(int i = 0; i < 9; i++) {
            this.mineInventory.setItem(i, new GuiItem(unknownBuilder.colorize().build(), event -> {
                if(Math.random() >= 0.44) {
                    this.gambleUser.addBombsLoss(bet);
                    player.closeInventory();
                    EconomyUtils.withdrawBalance(player, bet);
                    player.playSound(player.getLocation(), Sound.EXPLODE, 5.0F, 2.0F);
                    TitleUtils.sendTitle(player, CC.translate("&c&lBOOM!"), CC.translate("&7You clicked a bomb!"), 1, 3, 1);
                } else {
                    this.gambleUser.addBombsWin(bet*2);
                    player.closeInventory();
                    player.playSound(player.getLocation(), Sound.SUCCESSFUL_HIT, 2.0F, 2.0F);
                    TitleUtils.sendTitle(player, CC.translate("&a&lSAFE!"), CC.translate("&7You're safe from exploding..."), 1, 3, 1);
                    EconomyUtils.depositBalance(player, bet);
                }
            }));
        }
    }

    private void openMediumMinesGame(Player player, double bet) {
        this.mineInventory = new Gui(6, "Medium Bomb Game");
        this.mineInventory.getFiller().fillBorder(new GuiItem(createFillerItem()));
        ItemBuilder unknownBuilder = new ItemBuilder(Material.ENDER_CHEST, "&f&l???");
        for(int i = 0; i < 28; i++) {
            this.mineInventory.addItem(new GuiItem(unknownBuilder.colorize().build(), event -> {
                if(Math.random() >= 0.29) {
                    EconomyUtils.withdrawBalance(player, bet);
                    this.gambleUser.addBombsLoss(bet);
                    player.closeInventory();
                    player.playSound(player.getLocation(), Sound.EXPLODE, 5.0F, 2.0F);
                    TitleUtils.sendTitle(player, CC.translate("&c&lBOOM!"), CC.translate("&7You clicked a bomb!"), 1, 3, 1);
                } else {
                    this.gambleUser.addBombsWin(bet*3);
                    player.closeInventory();
                    player.playSound(player.getLocation(), Sound.SUCCESSFUL_HIT, 2.0F, 2.0F);
                    TitleUtils.sendTitle(player, CC.translate("&a&lSAFE!"), CC.translate("&7You're safe from exploding..."), 1, 3, 1);
                    EconomyUtils.depositBalance(player, bet*2);
                }
            }));
        }
    }

    private void openHardMinesGame(Player player, double bet) {
        this.mineInventory = new Gui(6, "Medium Bomb Game");
        ItemBuilder unknownBuilder = new ItemBuilder(Material.ENDER_CHEST, "&f&l???");
        for(int i = 0; i < 54; i++) {
            this.mineInventory.addItem(new GuiItem(unknownBuilder.colorize().build(), event -> {
                if(Math.random() >= 0.15) {
                    EconomyUtils.withdrawBalance(player, bet);
                    this.gambleUser.addBombsLoss(bet);
                    player.closeInventory();
                    player.playSound(player.getLocation(), Sound.EXPLODE, 5.0F, 2.0F);
                    TitleUtils.sendTitle(player, CC.translate("&c&lBOOM!"), CC.translate("&7You clicked a bomb!"), 1, 3, 1);
                } else {
                    this.gambleUser.addBombsWin(bet*5);
                    player.closeInventory();
                    player.playSound(player.getLocation(), Sound.SUCCESSFUL_HIT, 2.0F, 2.0F);
                    TitleUtils.sendTitle(player, CC.translate("&a&lSAFE!"), CC.translate("&7You're safe from exploding..."), 1, 3, 1);
                    EconomyUtils.depositBalance(player, bet*4);
                }
            }));
        }
    }


    private ItemStack createFillerItem() {
        ItemStack item = new ItemStack(Material.STAINED_GLASS_PANE, 1, DyeColor.GRAY.getData());
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(CC.translate("&cCranked&fPvP"));
        item.setItemMeta(meta);
        return item;
    }
}
