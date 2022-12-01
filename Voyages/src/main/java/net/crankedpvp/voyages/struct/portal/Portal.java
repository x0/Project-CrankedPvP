package net.crankedpvp.voyages.struct.portal;

import com.gmail.filoghost.holographicdisplays.api.Hologram;
import com.gmail.filoghost.holographicdisplays.api.HologramsAPI;
import com.gmail.filoghost.holographicdisplays.api.line.TextLine;
import lombok.Getter;
import net.crankedpvp.crankedutils.utils.BlockUtil;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.voyages.VoyagePlugin;
import org.bukkit.Location;

import static net.crankedpvp.voyages.struct.voyage.Voyage.MAX_AMOUNT_OF_PARTICIPANTS;


@Getter
public class Portal {

    private final Location location;
    private int timeUtilPortalCloses;
    private final Hologram hologram;

    public Portal(Location location) {
        this.location = location;
        this.timeUtilPortalCloses = 45;

        this.hologram = HologramsAPI.createHologram(VoyagePlugin.getInstance(), location.clone().add(0.5, 2, 0.5));
        this.hologram.appendTextLine("");
        this.hologram.appendTextLine("");
    }

    public void updateHologram(int amountOfParticipants) {
        ((TextLine) this.hologram.getLine(0)).setText(CC.translate("&c" + amountOfParticipants + "&8/&c" + MAX_AMOUNT_OF_PARTICIPANTS + " &7players" ));
        ((TextLine) this.hologram.getLine(1)).setText(CC.translate("&cClosing in " + this.timeUtilPortalCloses + " seconds."));
    }

    public void delete() {
        this.deleteHologram();
        this.removePortalBlocks();
    }

    private void deleteHologram() {
        this.hologram.delete();
    }

    public void decrementTimeBeforePortalCloses() {
        this.timeUtilPortalCloses--;
    }

    private void removePortalBlocks() {
        for (int i = -2; i <= 2; i++) {
            for (int j = -2; j <= 2; j++) {
                BlockUtil.setAir(this.location.getWorld(), this.location.getBlockX() + i, this.location.getBlockY(), this.location.getBlockZ() + j, false);
            }
        }
    }
}
