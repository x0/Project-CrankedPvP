package net.crankedpvp.crankedutils.utils;

import net.crankedpvp.crankedutils.CrankedUtils;
import net.crankedpvp.crankedutils.utils.cache.CachedPlayer;
import net.crankedpvp.crankedutils.utils.cache.cooldown.CurrentCooldown;
import org.bukkit.entity.Player;

public class CooldownUtils {

    public static void registerCooldown(Player player, CurrentCooldown cache) {
        CachedPlayer cachedPlayer = CrankedUtils.getInstance().getCacheManager().getCachedPlayer(player);
        cachedPlayer.registerCache(cache);
    }

    public static void removeCooldown(Player player, String cacheName) {
        CachedPlayer cachedPlayer = CrankedUtils.getInstance().getCacheManager().getCachedPlayer(player);
        cachedPlayer.removeCache(cacheName);
    }

    public static String getFormattedCooldown(Player player, String cache) {
        CachedPlayer cachedPlayer = CrankedUtils.getInstance().getCacheManager().getCachedPlayer(player);
        return ((CurrentCooldown)cachedPlayer.getCache(cache)).getFormattedTime();
    }

    public static boolean isCooldownActive(Player player, String cache) {
        CachedPlayer cachedPlayer = CrankedUtils.getInstance().getCacheManager().getCachedPlayer(player);
        return cachedPlayer.hasCache(cache) && ((CurrentCooldown)cachedPlayer.getCache(cache)).isActive();
    }
}
