package net.crankedpvp.gambling.data;

import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.gambling.crash.struct.CrashGraph;
import net.crankedpvp.storageutils.utils.KeyToSave;

import java.util.ArrayList;
import java.util.UUID;

@Getter
@Setter
public class GambleUser implements KeyToSave {
    private UUID uuid;

    private int coinflipWins;
    private long coinflipWinnings;
    private int coinflipLosses;
    private long coinflipLosings;
    private long coinFlipTaxesPaid;
    private double jackpotWins;
    private long jackpotWinnings;
    private double jackpotTicketsPurchased;
    private CrashGraph crashGraph;

    public GambleUser(UUID uuid) {
        this.uuid = uuid;
        this.coinflipWins = 0;
        this.coinflipWinnings = 0;
        this.coinflipLosses = 0;
        this.coinflipLosings = 0;
        this.jackpotTicketsPurchased = 0;
        this.jackpotWinnings = 0;
        this.jackpotWins = 0;
        this.crashGraph = new CrashGraph(uuid, new ArrayList<>());
    }


    public void addJackpotWin(double amountWon) {
        this.jackpotWins++;
        this.jackpotWinnings+=amountWon;
    }

    public void addJackpotTickets(int tickets) {
        this.jackpotTicketsPurchased+=tickets;
    }

    public void addCoinflipWin(double amountWon) {
        this.coinflipWins++;
        this.coinflipWinnings+=amountWon;
    }

    public void addCoinflipLoss(double amountLost) {
        this.coinflipLosses++;
        this.coinflipLosings+=amountLost;
    }

    public String getCoinflipWinLossRatio(String delimeter) {
        return getCoinflipWins() + delimeter + getCoinflipLosses();
    }

    public void addCoinflipTax(double tax) {
        this.coinFlipTaxesPaid+=tax;
    }

    @Override
    public String getKey() {
        return uuid.toString();
    }

    @Override
    public void setKey(String s) {
        this.uuid = UUID.fromString(s);
    }

}
