package net.crankedpvp.cratekeys.data;


import net.crankedpvp.cratekeys.enums.CrateKeyType;
import org.bukkit.Location;

public class CrateData {
    private CrateKeyType crate;

    private Location location;

    public CrateData(CrateKeyType crate, Location location) {
        this.crate = crate;
        this.location = location;
    }

    public CrateKeyType getCrateType() {
        return this.crate;
    }

    public Location getLocation() {
        return this.location;
    }
}
