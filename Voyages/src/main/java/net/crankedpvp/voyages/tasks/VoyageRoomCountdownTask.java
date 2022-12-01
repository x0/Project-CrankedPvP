package net.crankedpvp.voyages.tasks;

import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.TitleUtils;
import net.crankedpvp.voyages.struct.player.VoyagePlayer;
import net.crankedpvp.voyages.struct.room.VoyageRoom;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.Arrays;
import java.util.List;

public class VoyageRoomCountdownTask extends BukkitRunnable {

    private static final List<Integer> WHEN_TO_DISPLAY_TITLE = Arrays.asList(15, 10, 5, 4, 3, 2, 1);
    private static final int COUNTDOWN_TIME = 15;

    private final VoyageRoom<?> voyageRoom;
    private int timeLeft;

    public VoyageRoomCountdownTask(VoyageRoom<?> voyageRoom) {
        this.voyageRoom = voyageRoom;
        this.timeLeft = COUNTDOWN_TIME;
    }

    @Override
    public void run() {
        if (this.timeLeft <= 0)  {
            this.cancel();
            this.voyageRoom.finishCountdown();
            return;
        }

        if (WHEN_TO_DISPLAY_TITLE.contains(this.timeLeft)) {
            this.voyageRoom.getVoyagePlayers().values()
                    .stream()
                    .map(VoyagePlayer::getPlayer)
                    .forEach(player -> TitleUtils.sendTitle(player, CC.translate("&c&l" + this.voyageRoom.getName() + " Room"), CC.translate("&7Starting in &n" + this.timeLeft + "&r &7seconds"), 0, 1, 0));
        }

        this.timeLeft--;
    }
}
