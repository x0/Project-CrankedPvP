package net.crankedpvp.voyages.struct.portal;

import lombok.Getter;
import lombok.Setter;
import org.bukkit.Location;

@Getter
public class VoyagePortal {

    private final Location portalLocation;

    @Setter
    private int timeUntilClose;

    public VoyagePortal(Location portalLocation) {
        this.portalLocation = portalLocation;
        this.timeUntilClose = 45;
    }
}
