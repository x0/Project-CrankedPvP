package net.crankedpvp.crankedcore.tasks;

import net.crankedpvp.crankedcore.CrankedCore;
import net.crankedpvp.crankedcore.struct.GiveAway;
import org.bukkit.scheduler.BukkitRunnable;

public class GiveAwayTask extends BukkitRunnable {
    GiveAway giveAway = CrankedCore.getInstance().getGiveAwayManager().currentGiveAway;
    int timeLeft = giveAway.getTimeInSeconds();

    @Override
    public void run() {

        switch (timeLeft) {
            case 0:
                CrankedCore.getInstance().getGiveAwayManager().endGiveAway();
                break;
            case 1:
                CrankedCore.getInstance().getGiveAwayManager().announce(1, giveAway);
                break;
            case 2:
                CrankedCore.getInstance().getGiveAwayManager().announce(2, giveAway);
                break;
            case 3:
                CrankedCore.getInstance().getGiveAwayManager().announce(3, giveAway);
                break;
            case 4:
                CrankedCore.getInstance().getGiveAwayManager().announce(4, giveAway);
                break;
            case 5:
                CrankedCore.getInstance().getGiveAwayManager().announce(5, giveAway);
                break;
            case 10:
                CrankedCore.getInstance().getGiveAwayManager().announce(10, giveAway);
                break;
            case 15:
                CrankedCore.getInstance().getGiveAwayManager().announce(15, giveAway);
                break;
            case 30:
                CrankedCore.getInstance().getGiveAwayManager().announce(30, giveAway);
                break;
            case 45:
                CrankedCore.getInstance().getGiveAwayManager().announce(45, giveAway);
                break;

        }
        timeLeft--;


    }
}
