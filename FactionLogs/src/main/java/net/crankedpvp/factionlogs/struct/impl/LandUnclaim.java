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
public class LandUnclaim extends FactionLog {
    private final String uuid;
    private final Location fLocation;

    public LandUnclaim(UUID uuid, Location fLocation) {
        super(LogType.UNCLAIM);
        this.uuid = uuid.toString();
        this.fLocation = fLocation;
    }

    public LandUnclaim(UUID uuid, Location fLocation, long time) {
        super(LogType.UNCLAIM);
        this.uuid = uuid.toString();
        this.fLocation = fLocation;
        super.setTime(time);
    }

    @Override
    public String toString() {
        return "(" + TimeDateUtils.splitToComponentTimes((System.currentTimeMillis() - getTime()) / 1000) + "ago) " + Bukkit.getOfflinePlayer(UUID.fromString(uuid)).getName() + " unclaimed land at " + LocationUtils.locToString(fLocation);
    }
}
