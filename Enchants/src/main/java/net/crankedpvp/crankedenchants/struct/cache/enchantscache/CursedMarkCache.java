package net.crankedpvp.crankedenchants.struct.cache.enchantscache;

import net.crankedpvp.crankedutils.utils.cache.Cache;

public class CursedMarkCache extends Cache {

    private long lastProcTime;

    public CursedMarkCache() {
        super("cursed_mark");
        this.lastProcTime = 0;
    }

    public boolean isActive() {
        return this.lastProcTime + 4000L > System.currentTimeMillis();
    }

    public void updateLastProcTime() {
        this.lastProcTime = System.currentTimeMillis();
    }
}
