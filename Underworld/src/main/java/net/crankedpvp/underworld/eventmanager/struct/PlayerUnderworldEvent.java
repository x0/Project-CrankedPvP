package net.crankedpvp.underworld.eventmanager.struct;


import lombok.Getter;
import net.crankedpvp.underworld.UnderworldPlugin;
import org.bukkit.entity.Player;

import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

@Getter
public class PlayerUnderworldEvent {
    private final UUID playerUUID;
    private final EventType eventType;
    private final double multiplier;
    private long timeLeftInMs;

    public PlayerUnderworldEvent(Player player, EventType eventType, long timeLeftInMs) {
        this.playerUUID = player.getUniqueId();
        this.eventType = eventType;
        this.multiplier = this.generateMultiplier();
        this.timeLeftInMs = timeLeftInMs;
    }

    public PlayerUnderworldEvent(Player player, EventType eventType, double multiplier, long timeLeftInMs) {
        this.playerUUID = player.getUniqueId();
        this.eventType = eventType;
        this.multiplier = multiplier;
        this.timeLeftInMs = timeLeftInMs;
    }

    public PlayerUnderworldEvent(Player player, EventType eventType, double multiplier) {
        this.playerUUID = player.getUniqueId();
        this.eventType = eventType;
        this.multiplier = multiplier;
        this.timeLeftInMs = TimeUnit.HOURS.toMillis(1);
    }

    public PlayerUnderworldEvent(Player player) {
        this.playerUUID = player.getUniqueId();
        this.eventType = EventType.values()[ThreadLocalRandom.current().nextInt(EventType.values().length)];
        this.multiplier = this.generateMultiplier();
        this.timeLeftInMs = TimeUnit.HOURS.toMillis(1);
    }

    public void tickDown() {
        this.timeLeftInMs = this.timeLeftInMs - 1000;
    }

    public void tickDown(int seconds) {
        this.timeLeftInMs = this.timeLeftInMs - (1000L * seconds);
    }

    public boolean doesBroadcast() {
        int minutes = (int) ((this.timeLeftInMs/1000)/60);
        switch(minutes) {
            case 30:
            case 15:
            case 10:
            case 5:
            case 1:
                return true;
            default:
                return false;
        }
    }

    private double generateMultiplier() {
        return ThreadLocalRandom.current().nextDouble(1, this.getEventType().getMaxMultiplier());
    }

    public int getTimeLeftInSeconds() {
        return (int) this.timeLeftInMs / 1000;
    }

    public void start() {
        UnderworldPlugin.getInstance().getPlayerEventManager().addEvent(this);
    }
}
