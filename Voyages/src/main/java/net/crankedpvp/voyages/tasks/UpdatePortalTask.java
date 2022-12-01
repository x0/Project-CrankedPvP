package net.crankedpvp.voyages.tasks;

import net.crankedpvp.voyages.struct.portal.Portal;
import net.crankedpvp.voyages.struct.voyage.Voyage;
import org.bukkit.scheduler.BukkitRunnable;

public class UpdatePortalTask extends BukkitRunnable {

    private final Voyage voyage;
    private final Portal portal;

    public UpdatePortalTask(Voyage voyage) {
        this.voyage = voyage;
        this.portal = this.voyage.getPortal();
    }

    @Override
    public void run() {
        if (this.portal.getTimeUtilPortalCloses() <= 0) {
            this.portal.delete();
            this.voyage.startVoyageRoom();
            this.cancel();
            return;
        }

        this.portal.updateHologram(this.voyage.getAmountOfParticipants());
        this.portal.decrementTimeBeforePortalCloses();
    }

}
