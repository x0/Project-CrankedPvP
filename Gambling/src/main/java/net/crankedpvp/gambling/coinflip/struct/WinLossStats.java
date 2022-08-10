/*
 * Decompiled with CFR 0.150.
 */
package net.crankedpvp.gambling.coinflip.struct;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class WinLossStats {

    private int wins;
    private int dailyWins;
    private long winnings = 0L;
    private long dailyWinnings;
    private int losses;
    private int dailyLosses;
    long losings = 0L;
    long dailyLosings;
    long taxesPaid;

    public WinLossStats() {
        this(0, 0, 0L, 0L, 0, 0, 0L, 0L, 0L);
    }

    public void clearDailyStats() {
        this.dailyLosings = 0L;
        this.dailyWinnings = 0L;
        this.dailyWins = 0;
        this.dailyLosses = 0;
    }
}

