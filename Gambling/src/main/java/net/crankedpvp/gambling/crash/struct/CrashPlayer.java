package net.crankedpvp.gambling.crash.struct;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.crankedpvp.gambling.GamblingPlugin;

import java.util.UUID;

@Getter @AllArgsConstructor
public class CrashPlayer {
    private UUID playerUUID;
    private double money;
    private Double cashout;

    public boolean isWinner() {
        if(cashout == null) return false;
        return cashout <= GamblingPlugin.getInstance().getCrashManager().getCurrentCrashX();
    }
}
