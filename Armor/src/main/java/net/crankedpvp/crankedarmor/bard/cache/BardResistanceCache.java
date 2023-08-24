package net.crankedpvp.crankedarmor.bard.cache;

import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class BardResistanceCache {

    private final Map<Player, Long> resistanceCache;

    public BardResistanceCache() {
        this.resistanceCache = new HashMap<>();
    }

    public boolean isInCache(Player player) {
        return this.resistanceCache.containsKey(player);
    }

    public void addPlayerToCache(Player player) {
        this.resistanceCache.put(player, System.currentTimeMillis() + 7*1000L);
    }

    public void addPlayerToCache(Player player, long time) {
        this.resistanceCache.put(player, System.currentTimeMillis() + time);
    }

    public void checkCache() {
        Set<Player> playersInCache = this.resistanceCache.keySet();
        for(Player player : playersInCache) {
            if(System.currentTimeMillis() > this.resistanceCache.get(player)) {
                this.resistanceCache.remove(player);
            }
        }
    }
}
