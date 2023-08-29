package net.crankedpvp.underworld.eventmanager.struct;

import lombok.Getter;
import net.crankedpvp.underworld.UnderworldPlugin;

import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

@Getter
public class GlobalUnderworldEvent {
    private final UUID id;
    private final EventType eventType;
    private final double multiplier;
    private long timeLeftInMs;

    public GlobalUnderworldEvent(EventType eventType, long timeLeftInMs) {
        this.id = UUID.randomUUID();
        this.eventType = eventType;
        this.multiplier = this.generateMultiplier();
        this.timeLeftInMs = timeLeftInMs;
    }

    public GlobalUnderworldEvent(EventType eventType, double multiplier, long timeLeftInMs) {
        this.id = UUID.randomUUID();
        this.eventType = eventType;
        this.multiplier = multiplier;
        this.timeLeftInMs = timeLeftInMs;
    }

    public GlobalUnderworldEvent(EventType eventType, double multiplier) {
        this.id = UUID.randomUUID();
        this.eventType = eventType;
        this.multiplier = multiplier;
        this.timeLeftInMs = TimeUnit.HOURS.toMillis(1);
    }

    public GlobalUnderworldEvent() {
        this.id = UUID.randomUUID();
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
        UnderworldPlugin.getInstance().getGlobalEventManager().addEvent(this);
    }
}
