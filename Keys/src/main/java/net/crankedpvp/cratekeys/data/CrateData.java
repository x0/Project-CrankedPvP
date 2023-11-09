package net.crankedpvp.cratekeys.data;


import lombok.Getter;
import net.crankedpvp.cratekeys.enums.CrateKeyType;
import org.bukkit.Location;

public class CrateData {

    private final CrateKeyType crate;
    @Getter
    private final Location location;

    public CrateData(CrateKeyType crate, Location location) {
        this.crate = crate;
        this.location = location;
    }

    public CrateKeyType getCrateType() {
        return this.crate;
    }

}
