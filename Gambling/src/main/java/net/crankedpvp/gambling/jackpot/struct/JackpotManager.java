/*
 * Decompiled with CFR 0.150.
 * 
 * Could not load the following classes:
 *  com.cosmicpvp.cosmicutils.customevents.CustomCosmicPlayerEvent
 *  com.cosmicpvp.cosmicutils.me.astropvp.cratekeys.net.astropvp.armorsets.utils.JSONUtils
 *  com.google.common.collect.Lists
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 *  com.google.gson.reflect.TypeToken
 *  org.bukkit.Bukkit
 *  org.bukkit.ChatColor
 *  org.bukkit.DyeColor
 *  org.bukkit.Material
 *  org.bukkit.OfflinePlayer
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Player
 *  org.bukkit.event.Event
 *  org.bukkit.me.astropvp.cratekeys.inventory.Inventory
 *  org.bukkit.plugin.java.JavaPlugin
 */
package net.crankedpvp.gambling.jackpot.struct;


import com.earth2me.essentials.api.NoLoanPermittedException;
import com.earth2me.essentials.api.UserDoesNotExistException;
import com.google.common.collect.Lists;
import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.EconomyUtils;
import net.crankedpvp.crankedutils.utils.StringUtils;
import net.crankedpvp.crankedutils.utils.TimeUtils;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.gambling.GamblingPlugin;
import net.crankedpvp.gambling.data.GambleUser;
import org.bukkit.*;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;

import java.text.DecimalFormat;
import java.util.*;
import java.util.concurrent.TimeUnit;

@Getter
@Setter
public class JackpotManager {
    private final DecimalFormat moneyFormat = new DecimalFormat("#,###.##");
    private Jackpot currentJackpot;
    private Map<UUID, GambleUser> jackpotHistory;
    private int defaultDrawTime = 1800;
    private LinkedList<GambleUser> sortedHistory = new LinkedList<>();
    private long lastListUpdate;


    public void onJackpotTick() {
        int secondsLeft = this.currentJackpot.getSecondsLeft();
        if (secondsLeft > 0) {
            if (secondsLeft == 300 || secondsLeft == 60 || secondsLeft == 30 || secondsLeft == 10 || secondsLeft <= 5 && secondsLeft > 0) {
                for (Player pl : Bukkit.getOnlinePlayers()) {
                    //if (this.toggledNofications.contains(pl.getUniqueId())) continue;

                    pl.sendMessage("");
                    pl.sendMessage(StringUtils.getCenteredMessage(CC.translate("&6&lJackpot")));
                    pl.sendMessage(StringUtils.getCenteredMessage(CC.translate("&fTime Remaining&7: &6" + (secondsLeft == 60 ? "60s" : TimeUtils.formatSeconds(secondsLeft).trim()))));
                    pl.sendMessage(StringUtils.getCenteredMessage(CC.translate("&fTotal Value&7: &a$" + this.getMoneyFormat().format(this.currentJackpot.getPlayerWinnings()))));
                    pl.sendMessage(StringUtils.getCenteredMessage(CC.translate("&7&o(( &f&o/jackpot buy (amount)&7&o to purchase tickets ))")));
                    pl.sendMessage("");

                }
            }
            this.currentJackpot.setSecondsLeft(secondsLeft - 1);
        } else {
            this.drawWinner();
        }
    }

    public void drawWinner() {
        UUID winner = this.currentJackpot.getRandomWinner();
        if (winner == null) {
            Bukkit.broadcastMessage(ChatColor.RED.toString() + ChatColor.BOLD + "(!) " + ChatColor.RED + "No Jackpot winner available due to no ticket sales!");
            this.startNewJackpot();
            return;
        }
        Bukkit.broadcastMessage("");
        Bukkit.broadcastMessage(ChatColor.GREEN + ChatColor.BOLD.toString() + "(!) " + Bukkit.getOfflinePlayer(winner).getName() + ChatColor.GREEN + " has won the " + ChatColor.GREEN + ChatColor.UNDERLINE + "/jackpot" + ChatColor.GREEN + " and received ");
        Bukkit.broadcastMessage(ChatColor.DARK_GREEN + ChatColor.BOLD.toString() + "$" + ChatColor.DARK_GREEN + this.moneyFormat.format(this.currentJackpot.getPlayerWinnings()) + ChatColor.GREEN + "! They purchased " + ChatColor.GREEN + this.moneyFormat.format(this.currentJackpot.getTicketsPurchased(winner)) + ChatColor.GREEN + " (" + this.moneyFormat.format(this.currentJackpot.getPercentHolder(winner)) + "%) ticket(s) out of the ");
        Bukkit.broadcastMessage(ChatColor.GREEN.toString() + this.moneyFormat.format(this.currentJackpot.getTicketsSold()) + ChatColor.GREEN + " ticket(s) sold!");
        Bukkit.broadcastMessage("");

        double winnings = this.currentJackpot.getPlayerWinnings();
        this.startNewJackpot();

        OfflinePlayer pl = Bukkit.getOfflinePlayer(winner);
        EconomyUtils.depositBalance(pl, winnings);
        GamblingPlugin.getInstance().getGambleManager().getGambleUser(winner).addJackpotWin(winnings);

    }

    public Inventory getJackpotConfirmMenu(int ticketsToBuy, double totalCost) {
        Inventory inv = Bukkit.createInventory(null, 9, "Confirm Ticket Purchase");
        for (int i = 5; i < 9; ++i) {
            inv.setItem(i, new ItemBuilder(Material.STAINED_GLASS_PANE,1, DyeColor.RED.getWoolData()).setName(ChatColor.RED + ChatColor.BOLD.toString() + "Cancel Purchase").setLore(Lists.newArrayList(ChatColor.GRAY + "Click to " + ChatColor.RED + "cancel" + ChatColor.GRAY + " ticket purchase.")).build());
        }
        ArrayList<String> lore = Lists.newArrayList(ChatColor.GRAY + "Click to " + ChatColor.GREEN + "confirm" + ChatColor.GRAY + " purchase of", ChatColor.GREEN + this.moneyFormat.format(ticketsToBuy) + ChatColor.GRAY + " ticket(s) for " + ChatColor.GREEN + ChatColor.BOLD + "$" + ChatColor.GREEN + this.moneyFormat.format(totalCost));
        if (ticketsToBuy > 1) {
            lore.add(ChatColor.GRAY + "at " + ChatColor.GREEN + ChatColor.BOLD.toString() + "$" + ChatColor.GREEN + this.moneyFormat.format(this.currentJackpot.getTicketPrice()) + "/ea");
        }
        for (int i = 0; i < 4; ++i) {
            inv.setItem(i, new ItemBuilder(Material.STAINED_GLASS_PANE,1, DyeColor.LIME.getWoolData()).setName(ChatColor.GREEN + ChatColor.BOLD.toString() + "Confirm Purchase").setLore(lore).build());
        }
        return inv;
    }

    public void startNewJackpot() {
        Bukkit.getLogger().info("(CosmicJackpot) Starting new JackPot" + (this.currentJackpot == null ? "!" : ", previous Jackpot: $" + this.currentJackpot.getTotalWinnings()));
        this.currentJackpot = new Jackpot(this.defaultDrawTime);
    }


}

