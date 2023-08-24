package net.crankedpvp.crankedarmor.bard.cache;

import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class BardStrengthCache {

    private final Map<Player, Long> strengthCache;

    public BardStrengthCache() {
        this.strengthCache = new HashMap<>();
    }

    public boolean isInCache(Player player) {
        return this.strengthCache.containsKey(player);
    }

    public void addPlayerToCache(Player player) {
        this.strengthCache.put(player, System.currentTimeMillis() + 7*1000L);
    }

    public void addPlayerToCache(Player player, long time) {
        this.strengthCache.put(player, System.currentTimeMillis() + time);
    }

    public void checkCache() {
        Set<Player> playersInCache = this.strengthCache.keySet();
        for(Player player : playersInCache) {
            if(System.currentTimeMillis() > this.strengthCache.get(player)) {
                this.strengthCache.remove(player);
            }
        }
    }
}
