package net.crankedpvp.voyages.tasks;

import com.gmail.filoghost.holographicdisplays.api.Hologram;
import com.gmail.filoghost.holographicdisplays.api.HologramsAPI;
import com.gmail.filoghost.holographicdisplays.api.line.TextLine;
import net.crankedpvp.crankedutils.utils.BlockUtil;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.voyages.VoyagePlugin;
import net.crankedpvp.voyages.struct.voyage.Voyage;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.scheduler.BukkitRunnable;

import static net.crankedpvp.voyages.struct.voyage.Voyage.MAX_AMOUNT_OF_PARTICIPANTS;

public class UpdatePortalTask extends BukkitRunnable {

    private final Hologram hologram;
    private final Location location;
    private final Voyage voyage;

    public UpdatePortalTask(Location location, Voyage voyage) {
        this.location = location;
        this.voyage = voyage;
        this.hologram = HologramsAPI.createHologram(VoyagePlugin.getInstance(), location.clone().add(0.5, 2, 0.5));
        this.hologram.appendTextLine("");
        this.hologram.appendTextLine("");
    }

    @Override
    public void run() {
        if (this.voyage.getTimeUtilPortalCloses() <= 0) {
            this.removePortalBlocks();
            this.hologram.delete();
            this.cancel();
            return;
        }

        ((TextLine) this.hologram.getLine(0)).setText(CC.translate("&c" + this.voyage.getAmountOfParticipants() + "&8/&c" + MAX_AMOUNT_OF_PARTICIPANTS + " &7players" ));
        ((TextLine) this.hologram.getLine(1)).setText(CC.translate("&cClosing in " + this.voyage.getTimeUtilPortalCloses() + " seconds."));

        this.voyage.decrementTimeBeforePortalCloses();
    }

    private void removePortalBlocks() {
        for (int i = -2; i < 2; i++) {
            for (int j = -2; j < 2; j++) {
                BlockUtil.setAir(this.location.getWorld(), this.location.getBlockX() + i, this.location.getBlockY(), this.location.getBlockZ() + j, false);
            }
        }
    }
}
