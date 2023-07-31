package net.crankedpvp.factionlogs.struct.impl;

import lombok.Getter;
import net.crankedpvp.factionlogs.enums.LogType;
import net.crankedpvp.factionlogs.struct.FactionLog;
import net.crankedpvp.factionlogs.utils.LocationUtils;
import net.crankedpvp.factionlogs.utils.TimeDateUtils;
import org.bukkit.Bukkit;
import org.bukkit.Location;

import java.util.UUID;

@Getter
public class LandClaim extends FactionLog {
    private final String uuid;
    private final Location fLocation;

    public LandClaim(UUID uuid, Location fLocation) {
        super(LogType.CLAIM);
        this.uuid = uuid.toString();
        this.fLocation = fLocation;
    }

    public LandClaim(UUID uuid, Location fLocation, long time) {
        super(LogType.CLAIM);
        this.uuid = uuid.toString();
        this.fLocation = fLocation;
        super.setTime(time);
    }


    @Override
    public String toString() {
        return "(" + TimeDateUtils.splitToComponentTimes((System.currentTimeMillis() - getTime()) / 1000) + "ago) " + Bukkit.getOfflinePlayer(UUID.fromString(uuid)).getName() + " claimed land at " + LocationUtils.locToString(fLocation);
    }
}
