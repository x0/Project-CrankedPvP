package net.crankedpvp.crankedenchants.struct.cache.enchantscache;

import net.crankedpvp.crankedutils.utils.cache.Cache;

public class SpectralCache  extends Cache {

    private long lastProcTime;

    public SpectralCache() {
        super("spectral");
        this.lastProcTime = 0;
    }

    public boolean isActive() {
        return this.lastProcTime + 3000L > System.currentTimeMillis();
    }

    public void updateLastProcTime() {
        this.lastProcTime = System.currentTimeMillis();
    }
}