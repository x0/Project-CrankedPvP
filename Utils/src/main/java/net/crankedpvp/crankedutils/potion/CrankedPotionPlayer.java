package net.crankedpvp.crankedutils.potion;

import lombok.Getter;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Getter
public class CrankedPotionPlayer {
    private final Map<String, PotionCache> potionCacheMap;
    private final UUID uuid;
    public CrankedPotionPlayer(UUID uuid) {
        this.potionCacheMap = new HashMap<>();
        this.uuid = uuid;
    }

    public boolean hasPotionEffect(PotionEffectType type) {
        for (PotionCache potionCache : potionCacheMap.values()) {
            if (potionCache.getType() == type) {
                return true;
            }
        }
        return false;
    }


    public int getHighestLevel(PotionEffectType type) {
        int highest = -1;

        for (PotionCache potionCache : potionCacheMap.values()) {
            if (potionCache.getType() == type) {
                if (highest < potionCache.getLevel()) {
                    highest = potionCache.getLevel();
                }
            }
        }
        return highest;
    }

    public boolean isInCache(PotionEffectType potionEffectType) {
        for(PotionCache value : potionCacheMap.values()) {
            if(value.getType().equals(potionEffectType)) return true;
        }
        return false;
    }

    public PotionCache getPotionCacheOfHighestLevel(PotionEffectType type) {
        PotionCache highest = null;
        for (PotionCache potionCache : potionCacheMap.values()) {
            if (potionCache.getType() == type) {
                if (highest == null) {
                    highest = potionCache;
                }
                if (highest.getLevel() < potionCache.getLevel()) {
                    highest = potionCache;
                }
            }
        }
        return highest;
    }

    /*
    BRYS METHOD
    public void addPotionEffect(PotionEffectType type, int level, int duration, String id) {
        potionCacheMap.put(id, new PotionCache(level, duration, type, id));
        if (getHighestLevel(type) >= level) {
            if(isPlayerOnline()) {
                Player player = Bukkit.getPlayer(uuid);
                player.removePotionEffect(type);
                player.addPotionEffect(new PotionEffect(type, duration, level-1));
            }
        }
    }

     */



    public void addPotionEffect(PotionEffectType type, int level, int duration, String id) {
        //if(id.equals("LeviathanExtraHealth") && potionCacheMap.containsKey(id)) return;
        //if (getHighestLevel(type) >= level) {
        if (getHighestLevel(type) < level) {
            if(isPlayerOnline()) {
                Player player = Bukkit.getPlayer(uuid);
                player.removePotionEffect(type);
                player.addPotionEffect(new PotionEffect(type, duration, level-1));
            }
        }

        potionCacheMap.put(id, new PotionCache(level, duration, type, id));
    }

    public void addPotionEffect(PotionEffectType type, int level, String id) {
        //if (getHighestLevel(type) >= level) {
        if (getHighestLevel(type) < level) {
            if(isPlayerOnline()) {
                Player player = Bukkit.getPlayer(uuid);
                player.removePotionEffect(type);
                player.addPotionEffect(new PotionEffect(type, Integer.MAX_VALUE, level-1));
            }
        }
        potionCacheMap.put(id, new PotionCache(level, Integer.MAX_VALUE, type, id));
    }

    //This means, if player already has enchant x, it will add y to the level
    public void addExtraPotionEffect(PotionEffectType type, int level, int duration, String id) {
        if (!hasPotionEffect(type)) {
            addPotionEffect(type, level, duration, id);
        } else {
            int newLevel = getHighestLevel(type) + level;
            addPotionEffect(type, newLevel, duration, id);
        }
    }

    //This means, if player already has enchant x, it will add y to the level
    public void addExtraPotionEffect(PotionEffectType type, int level, String id) {
        if (!hasPotionEffect(type)) {
            addPotionEffect(type, level,  id);
        } else {
            int newLevel = getHighestLevel(type) + level;
            addPotionEffect(type, newLevel,  id);
        }
    }

    public void removePotionEffect(String id) {
        PotionCache potionCache = potionCacheMap.get(id);
        if(!isPlayerOnline()) return;
        Player player = Bukkit.getPlayer(uuid);
        potionCacheMap.remove(id);
        if (potionCache == null) return;
        if (player == null) return;
        if (player.hasPotionEffect(potionCache.getType())) {
            player.removePotionEffect(potionCache.getType());
        }
        PotionCache newCache = getPotionCacheOfHighestLevel(potionCache.getType());
        if (newCache != null) {
            player.addPotionEffect(new PotionEffect(newCache.getType(), newCache.getDuration(), newCache.getLevel()-1));
        }
    }

    public void clearEffects() {
        this.getPotionCacheMap().clear();
    }

    private boolean isPlayerOnline() {
        OfflinePlayer offlinePlayer = Bukkit.getOfflinePlayer(uuid);
        return offlinePlayer.isOnline();
    }

    private Player getPlayerFromUUIDIfOnline() {
        if(isPlayerOnline()) return Bukkit.getPlayer(uuid);
        return null;
    }

}
