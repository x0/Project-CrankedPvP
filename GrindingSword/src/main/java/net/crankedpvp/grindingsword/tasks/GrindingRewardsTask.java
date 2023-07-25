package net.crankedpvp.grindingsword.tasks;

import net.crankedpvp.grindingsword.cache.CacheStorage;
import net.crankedpvp.grindingsword.cache.PlayerCache;
import org.bukkit.scheduler.BukkitRunnable;

public class GrindingRewardsTask extends BukkitRunnable {


    @Override
    public void run() {
        CacheStorage.getCacheStorage().getPlayersInCache().values().forEach(PlayerCache::giveRewardsToPlayer);
    }
}
