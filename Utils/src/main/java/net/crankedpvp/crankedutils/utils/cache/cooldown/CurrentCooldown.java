package net.crankedpvp.crankedutils.utils.cache.cooldown;

import net.crankedpvp.crankedutils.utils.TimeUtils;
import net.crankedpvp.crankedutils.utils.cache.Cache;
import lombok.Getter;

@Getter
public abstract class CurrentCooldown extends Cache {

    private final long started;
    private final long duration;

    public CurrentCooldown(String name, int durationInSeconds) {
        super(name);
        this.started = System.currentTimeMillis();
        this.duration = durationInSeconds * 1000L;
    }

    public CurrentCooldown(String name, long durationInMs) {
        super(name);
        this.started = System.currentTimeMillis();
        this.duration = durationInMs;
    }

    public boolean isActive() {
        return this.started + this.duration > System.currentTimeMillis();
    }

    public String getFormattedTime() {
        return TimeUtils.formatSeconds((this.started + this.duration - System.currentTimeMillis())/1000);
    }
}
