package net.crankedpvp.grindingsword.cache;

import lombok.Getter;
import net.crankedpvp.grindingsword.struct.GrindingSword;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;

public class CacheStorage {

    @Getter
    private static CacheStorage cacheStorage;

    private final Map<Player, PlayerCache> playerCacheMap;

    public CacheStorage() {
        cacheStorage = this;
        this.playerCacheMap = new HashMap<>();
    }

    public Map<Player, PlayerCache> getPlayersInCache() {
        return this.playerCacheMap;
    }

    public void removePlayerFromCache(Player player) {
        this.playerCacheMap.remove(player);
    }

    public void putPlayerInCache(Player player) {
        PlayerCache playerCache = new PlayerCache(player);
        playerCacheMap.put(player, playerCache);
    }

    public void putPlayerInCache(Player player, GrindingSword grindingSword) {
        PlayerCache playerCache = new PlayerCache(player);
        playerCache.setGrindingSword(grindingSword);
        playerCacheMap.put(player, playerCache);
    }

    public PlayerCache getPlayerCache(Player player) {
        return this.playerCacheMap.get(player);
    }

    public boolean isCached(Player player) {
        return this.playerCacheMap.containsKey(player);
    }

}
