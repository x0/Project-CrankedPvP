package net.crankedpvp.crankedenchants.struct.cache.enchantscache;

import net.crankedpvp.crankedutils.utils.cache.Cache;

public class LockdownCache extends Cache {

    public static final long DURATION_IN_SECONDS = 20;
    private long lastProcTime;

    public LockdownCache() {
        super("lockdown");
        this.lastProcTime = 0;
    }

    public long getTimeLeft() {
        return this.lastProcTime + (DURATION_IN_SECONDS * 1000L) - System.currentTimeMillis();
    }

    public boolean isActive() {
        return this.lastProcTime + (DURATION_IN_SECONDS * 1000L) > System.currentTimeMillis();
    }

    public void updateLastProcTime() {
        this.lastProcTime = System.currentTimeMillis();
    }
}
