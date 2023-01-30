package net.crankedpvp.crankedenchants.struct.cache.enchantscache;

import net.crankedpvp.crankedutils.utils.cache.Cache;

public class RotAndDecayCache extends Cache {

    private long lastProcTime;

    public RotAndDecayCache() {
        super("rot_and_decay");
        this.lastProcTime = 0;
    }

    public boolean isActive() {
        return this.lastProcTime + 5000L > System.currentTimeMillis();
    }

    public void updateLastProcTime() {
        this.lastProcTime = System.currentTimeMillis();
    }
}
