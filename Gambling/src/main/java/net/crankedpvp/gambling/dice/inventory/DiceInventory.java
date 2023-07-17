package net.crankedpvp.gambling.dice.inventory;

import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.EconomyUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.gambling.GamblingPlugin;
import net.crankedpvp.gambling.data.GambleUser;
import net.crankedpvp.gambling.dice.DiceAPI;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.concurrent.ThreadLocalRandom;

public class DiceInventory {

    private static final DecimalFormat decimalFormat = new DecimalFormat("#.##");
    private static final DecimalFormat moneyFormat = new DecimalFormat("#,###");

    @Setter @Getter
    private long lastBet = System.currentTimeMillis();

    private final Player player;
    private final GambleUser gambleUser;

    @Getter @Setter
    private double diceMultiplier;

    private final Gui diceInventory;

    public Gui getUI() {
        return this.diceInventory;
    }

    public DiceInventory(Player player) {
        this.player = player;
        this.diceInventory = new Gui(3, "Cranked Dice");
        this.diceInventory.setDefaultClickAction(event -> event.setCancelled(true));
        this.gambleUser = GamblingPlugin.getInstance().getGambleManager().getGambleUser(player.getUniqueId());

        this.gambleUser.setDiceWager(0);
        this.setupInventory();
    }

    public DiceInventory(Player player, double bet) {
        this.player = player;
        this.diceInventory = new Gui(3, "Cranked Dice");
        this.diceInventory.setDefaultClickAction(event -> event.setCancelled(true));
        this.gambleUser = GamblingPlugin.getInstance().getGambleManager().getGambleUser(player.getUniqueId());

        this.gambleUser.setDiceWager(bet);
        this.setupInventory();
    }

    private void setupInventory() {
        this.addInformationButton();
        this.addMainButton();
        this.addWagerButton();
        this.addTargetMultiplierButton();
        this.addDoubleBetButton();
        this.addHalfBetButton();
        this.updateMaxBetButton();
        this.setSurroundingPanes((short) 15);
    }

    private void addInformationButton() {
        ItemStack itemStack = new ItemBuilder(Material.SIGN, "&b&lDice Information",
                "&bDice &7is a game of luck that involves",
                "&7setting a &eTarget Multiplier &7and a",
                "&bWager&7. Your wager is the amount of money",
                "&7you are betting in each turn. Your target",
                "&7multiplier is the amount you intend to",
                "&7multiply your money by",
                "",
                "&7To set your &eTarget Multiplier&7, simply",
                "&7type &f/dice target <target>&7. For",
                "&7example you could set your target to 4x",
                "&fvia &f/dice target 4",
                "",
                "&7To set your &bWager&7, you similarly do",
                "&f/dice <wager>&7, e.g &f/dice 5000",
                "&7Meaning that each bet will now cost $5,000",
                "",
                "&7To play, set your desired wager and target",
                "&7multiplier, then click the BET button in",
                "&7the middle of the inventory.",
                "",
                "&7Red surrounding glass panes means you have",
                "&c&lLOST&7, whereas green glass panes means",
                "&7that you have &a&lWON&7. Best of luck!").colorize().build();
        this.diceInventory.setItem(2, 1, new GuiItem(itemStack));
    }

    private void addWagerButton() {
        ItemStack itemStack = new ItemBuilder(Material.PAPER, "&b&lWAGER", "&fCurrent Wager: &b$" + moneyFormat.format(this.gambleUser.getDiceWager()), "", "&e&lTIP &fUse /dice <amount> to edit your wager").colorize().build();
        this.diceInventory.setItem(1, 1, new GuiItem(itemStack));
    }

    private void updateWagerButton() {
        ItemStack itemStack = new ItemBuilder(Material.PAPER, "&b&lWAGER", "&fCurrent Wager: &b$" + moneyFormat.format(this.gambleUser.getDiceWager()), "", "&e&lTIP &fUse /dice <amount> to edit your wager").colorize().build();
        this.diceInventory.updateItem(1, 1, new GuiItem(itemStack));
    }

    private void addTargetMultiplierButton() {
        ItemStack itemStack = new ItemBuilder(Material.DOUBLE_PLANT, "&e&lMULTIPLIER", "&fCurrent Target Multiplier: &e" + decimalFormat.format(this.gambleUser.getDiceTargetMultiplier()) + "x", "", "&e&lTIP &fUse /dice target <multi> to edit your target").colorize().build();
        this.diceInventory.setItem(3, 1, new GuiItem(itemStack));
    }

    private void reAddBetModifierButtons() {
        this.addDoubleBetButton();
        this.addHalfBetButton();
    }

    private void addDoubleBetButton() {
        ItemStack itemStack = new ItemBuilder(Material.STAINED_GLASS_PANE, 1, (short)5, "&a&lDOUBLE WAGER", "&f$" + moneyFormat.format(this.gambleUser.getDiceWager() * 2)).colorize().build();
        this.diceInventory.updateItem(1, 9, new GuiItem(itemStack, event -> {
            double doubledWager = this.gambleUser.getDiceWager() * 2;
            if(!EconomyUtils.hasBalance(player, doubledWager)) {
                player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0f, 2.0f);
                player.sendMessage(CC.translate(DiceAPI.prefix + "&cYou cannot afford this wager"));
                return;
            }

            this.gambleUser.setDiceWager(doubledWager);
            this.updateWagerButton();
            player.playSound(player.getLocation(), Sound.SUCCESSFUL_HIT, 2.0f, 2.0f);
            player.sendMessage(CC.translate(DiceAPI.prefix + "&aYou have doubled your wager"));

            this.reAddBetModifierButtons();
        }));
    }

    private void addHalfBetButton() {
        ItemStack itemStack = new ItemBuilder(Material.STAINED_GLASS_PANE, 1, (short)14, "&c&lHALF WAGER", "&f$" + moneyFormat.format(this.gambleUser.getDiceWager() / 2)).colorize().build();
        this.diceInventory.updateItem(3, 9, new GuiItem(itemStack, event -> {
            double halvedWager = this.gambleUser.getDiceWager() / 2;
            if(halvedWager < 1) {
                player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0f, 2.0f);
                player.sendMessage(CC.translate(DiceAPI.prefix + "&cYou cannot wager lower than $1"));
                return;
            }

            this.gambleUser.setDiceWager(halvedWager);
            this.updateWagerButton();
            player.playSound(player.getLocation(), Sound.SUCCESSFUL_HIT, 2.0f, 2.0f);
            player.sendMessage(CC.translate(DiceAPI.prefix + "&aYou have halved your wager"));

            this.reAddBetModifierButtons();
        }));
    }

    private void updateMaxBetButton() {
        ItemStack itemStack = new ItemBuilder(Material.STAINED_GLASS_PANE, 1, (short)2, "&d&lMAX WAGER", "&f$" + moneyFormat.format(EconomyUtils.getBalance(this.player))).colorize().build();
        this.diceInventory.updateItem(2, 9, new GuiItem(itemStack, event -> {
            this.gambleUser.setDiceWager(EconomyUtils.getBalance(player));
            this.updateWagerButton();
            player.playSound(player.getLocation(), Sound.SUCCESSFUL_HIT, 2.0f, 2.0f);
            player.sendMessage(CC.translate(DiceAPI.prefix + "&aYou are now wagering all of your money"));
            this.reAddBetModifierButtons();
        }));
    }


    private void addMainButton() {
        String colour = this.gambleUser.getDiceTargetMultiplier() <= this.getDiceMultiplier() ? "&a&lBET" : "&c&lBET";
        Material material = this.gambleUser.getDiceTargetMultiplier() <= this.getDiceMultiplier() ? Material.SLIME_BALL : Material.FIREBALL;
        ItemStack itemStack = new ItemBuilder(material, colour, "&fLast Multi: " + this.gambleUser.getLastMultiAsString()).colorize().build();
        this.diceInventory.updateItem(2, 5, new GuiItem(itemStack, event -> {

            if(this.getLastBet() + 500 > System.currentTimeMillis()) {
                this.setLastBet(System.currentTimeMillis());
                player.sendMessage(CC.translate(DiceAPI.prefix + "&cPlease do not spam bet"));
                player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0f, 2.0f);
                return;
            }
            if(!EconomyUtils.hasBalance(player, this.gambleUser.getDiceWager())) {
                player.sendMessage(CC.translate(DiceAPI.prefix + "&cYou cannot afford this wager"));
                player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0f, 2.0f);
                event.setCancelled(true);
                return;
            }

            EconomyUtils.withdrawBalance(player, this.gambleUser.getDiceWager());
            if(this.gambleUser.getDiceTargetMultiplier() <= this.getRandomMulti()) {
                player.playSound(player.getLocation(), Sound.SUCCESSFUL_HIT, 2.0f, 2.0f);
                EconomyUtils.depositBalance(player, this.gambleUser.getDiceWager() * this.gambleUser.getDiceTargetMultiplier());
                this.setSurroundingPanes((short) 5);
                this.gambleUser.addDiceWin(this.gambleUser.getDiceWager() * this.gambleUser.getDiceTargetMultiplier());
            } else {
                player.playSound(player.getLocation(), Sound.FIZZ, 2.0f, 2.0f);
                this.setSurroundingPanes((short) 14);
                this.gambleUser.addDiceLoss(this.gambleUser.getDiceWager());
            }
            this.updateMaxBetButton();
            this.addMainButton();
        }));
    }

    public double getRandomMulti() {
        this.generateAndSetRandomMultiplier();
        this.gambleUser.setDiceLastMulti(this.getDiceMultiplier());
        return this.getDiceMultiplier();
    }

    public void generateAndSetRandomMultiplier() {
        if(Math.random() > 0.97) {
            this.setDiceMultiplier(1.0D);
            return;
        }

        if(Math.random() > 0.9997) {
            this.setDiceMultiplier(ThreadLocalRandom.current().nextDouble(351, 1250));
            return;
        }

        if(ThreadLocalRandom.current().nextInt(100) > 90) {
            this.setDiceMultiplier(1 + (Math.random() / 3));
            return;
        }

        if(ThreadLocalRandom.current().nextInt(100) > 50) {
            this.setDiceMultiplier(1 + Math.random());
            return;
        }

        if(ThreadLocalRandom.current().nextInt(100) > 50) {
            this.setDiceMultiplier(2 + Math.random());
            return;
        }

        if(ThreadLocalRandom.current().nextInt(100) > 45) {
            this.setDiceMultiplier(3 + Math.random());
            return;
        }

        if(ThreadLocalRandom.current().nextInt(100) > 40) {
            this.setDiceMultiplier(ThreadLocalRandom.current().nextDouble(4, 7));
            return;
        }

        if(ThreadLocalRandom.current().nextInt(100) > 35) {
            this.setDiceMultiplier(ThreadLocalRandom.current().nextDouble(8, 17));
            return;
        }

        if(ThreadLocalRandom.current().nextInt(100) > 30) {
            this.setDiceMultiplier(ThreadLocalRandom.current().nextDouble(18, 41) + Math.random());
            return;
        }

        if(ThreadLocalRandom.current().nextInt(100) > 25) {
            this.setDiceMultiplier(ThreadLocalRandom.current().nextDouble(42, 101) + Math.random());
            return;
        }

        if(ThreadLocalRandom.current().nextInt(100) > 20) {
            this.setDiceMultiplier(ThreadLocalRandom.current().nextDouble(102, 254) + Math.random());
            return;
        }

        if(ThreadLocalRandom.current().nextInt(100) > 15) {
            this.setDiceMultiplier(ThreadLocalRandom.current().nextDouble(255, 498) + Math.random());
            return;
        }

        this.setDiceMultiplier(ThreadLocalRandom.current().nextInt(499, 1250) + Math.random());
    }

    private void setSurroundingPanes(short colour) {
        ItemStack item = new ItemStack(Material.STAINED_GLASS_PANE, 1, colour);
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(CC.translate(""));
        item.setItemMeta(meta);
        for(int num : Arrays.asList(4, 12, 14, 22)) {
            this.diceInventory.updateItem(num, new GuiItem(item));
        }
    }



    private ItemStack createFillerItem() {
        ItemStack item = new ItemStack(Material.STAINED_GLASS_PANE, 1, DyeColor.GRAY.getData());
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(CC.translate(" "));
        item.setItemMeta(meta);
        return item;
    }

}
