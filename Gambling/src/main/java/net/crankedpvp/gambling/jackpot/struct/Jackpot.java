/*
 * Decompiled with CFR 0.150.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  net.milkbowl.vault.economy.EconomyResponse
 *  org.bukkit.Bukkit
 *  org.bukkit.OfflinePlayer
 *  org.bukkit.entity.Player
 */
package net.crankedpvp.gambling.jackpot.struct;

import com.google.common.collect.Lists;
import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.crankedutils.utils.EconomyUtils;
import net.milkbowl.vault.economy.EconomyResponse;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadLocalRandom;

@Getter
@Setter
public class Jackpot {
    public static transient double TAX = 0.1;
    private Map<UUID, Integer> entries = new ConcurrentHashMap<>();
    private long totalWinnings = 1;
    private int secondsLeft;

    public String toString() {
        return this.totalWinnings + " - " + this.secondsLeft + " " + this.entries.size() + " entries.";
    }

    public Jackpot(int timer) {
        this.secondsLeft = timer;
    }

    public void purchaseTicket(Player player, int tickets, int adjustedTickets) {
        double cost = tickets * this.getTicketPrice();
        EconomyResponse removed = EconomyUtils.getEconomy().withdrawPlayer(player, cost);
        if (!removed.transactionSuccess()) {
            Bukkit.getLogger().info("Transaction not successful for " + player.getName() + " for $" + cost + " with " + tickets + " tickets purchased!");
            return;
        }
        UUID uuid = player.getUniqueId();
        Integer current = this.entries.get(uuid);
        Bukkit.getLogger().info("(CrankedJackpot) Purchasing " + tickets + " ticket(s) for " + player.getName() + (current != null ? " with " + current + " current total." : "0 current") + " adjusted=" + adjustedTickets);
        if (adjustedTickets != tickets) {
            tickets = adjustedTickets;
        }
        this.entries.put(uuid, (current == null ? 0 : current) + tickets);
        this.totalWinnings = (long)((double)this.totalWinnings + cost);
    }

    public double getPercentHolder(Player player) {
        return this.getPercentHolder(player.getUniqueId());
    }

    public double getPercentHolder(UUID uuid) {
        int ticketsOwned = this.getTicketsPurchased(uuid);
        if (ticketsOwned <= 0) {
            return 0.0;
        }
        int totalTickets = this.getTicketsSold();
        if (totalTickets <= 0) {
            return 0.0;
        }
        return (double)ticketsOwned / (double)totalTickets * 100.0;
    }

    public int getTicketsPurchased(Player player) {
        return this.getTicketsPurchased(player.getUniqueId());
    }

    public int getTicketsPurchased(UUID uuid) {
        int found = 0;
        for (Map.Entry<UUID, Integer> entries : this.entries.entrySet()) {
            if (!entries.getKey().equals(uuid)) continue;
            found += entries.getValue();
        }
        return found;
    }

    public int getTicketPrice() {
        return 10000;
    }

    public int getTicketsSold() {
        int total = 0;
        for (Integer val : this.entries.values()) {
            total += val;
        }
        return total;
    }

    public long getPlayerWinnings() {
        long taxes = (long)((double)this.totalWinnings * TAX);
        return this.totalWinnings - taxes;
    }

    public UUID getRandomWinner() {
        if (this.entries.isEmpty()) {
            return null;
        }
        List<UUID> winnerPool = Lists.newArrayList();
        this.entries.forEach((info, values) -> {
            for (int i = 0; i < values; ++i) {
                winnerPool.add(info);
            }
        });
        Collections.shuffle(winnerPool);
        return winnerPool.get(ThreadLocalRandom.current().nextInt(winnerPool.size()));
    }


}

