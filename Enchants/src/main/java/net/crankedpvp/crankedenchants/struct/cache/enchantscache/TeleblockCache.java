package net.crankedpvp.crankedenchants.struct.cache.enchantscache;

import net.crankedpvp.crankedutils.utils.cache.Cache;
import lombok.Getter;

@Getter
public class TeleblockCache extends Cache {

    private int level;
    private int duration;
    private long lastProcTime;

    public TeleblockCache() {
        super("teleblock");
        this.lastProcTime = -1;
        this.duration = 0;
    }

    public boolean isTeleblockActive() {
        return lastProcTime + duration > System.currentTimeMillis();
    }

    public void procTeleblock(int level) {
        this.updateLastProcTime();
        this.updateLevel(level);
    }

    private void updateLastProcTime() {
        this.lastProcTime = System.currentTimeMillis();
    }

    private void updateLevel(int level) {
        this.level = level;
        this.updateDuration();
    }

    private void updateDuration() {
        this.duration = this.level * 4;
    }
}
