package net.crankedpvp.factionlogs.struct.impl;

import lombok.Getter;
import net.crankedpvp.factionlogs.enums.LogType;
import net.crankedpvp.factionlogs.struct.FactionLog;
import net.crankedpvp.factionlogs.utils.EntityUtils;
import net.crankedpvp.factionlogs.utils.LocationUtils;
import net.crankedpvp.factionlogs.utils.TimeDateUtils;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.EntityType;

import java.util.UUID;

@Getter
public class SpawnerBreak extends FactionLog {
    private final Integer amount;
    private final Location location;
    private final String entityType;
    private final String uuid;

    public SpawnerBreak(int amount, Location location, EntityType entityType, UUID uuid) {
        super(LogType.SPAWNER_BREAK);
        this.amount = amount;
        this.location = location;
        this.entityType = entityType.toString();
        this.uuid = uuid.toString();

    }

    public SpawnerBreak(int amount, Location location, EntityType entityType, UUID uuid, long time) {
        super(LogType.SPAWNER_BREAK);
        this.amount = amount;
        this.location = location;
        this.entityType = entityType.toString();
        this.uuid = uuid.toString();
        super.setTime(time);

    }

    @Override
    public String toString() {
        return "(" + TimeDateUtils.splitToComponentTimes((System.currentTimeMillis() - getTime()) / 1000) + "ago) " + Bukkit.getOfflinePlayer(UUID.fromString(getUuid())).getName() + " broke x" + getAmount() + " " + EntityUtils.getEntityName(EntityType.valueOf(getEntityType())) + " at " + LocationUtils.locToString(getLocation()) + ".";


    }
}
