package net.crankedpvp.grindingsword.listeners;

import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import net.crankedpvp.grindingsword.GrindingSwordAPI;
import net.crankedpvp.grindingsword.cache.CacheStorage;
import net.crankedpvp.grindingsword.cache.PlayerCache;
import net.crankedpvp.grindingsword.struct.GrindingSword;
import net.crankedpvp.spawners.events.StackedMobDeathEvent;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.inventory.ItemStack;

public class GrindingSwordDeathListener implements Listener {

    @EventHandler
    public void onDeath(StackedMobDeathEvent event) {
        if (event.getDamager() != null) {
            if(!(event.getDamager() instanceof Player)) return;
            Player player = ((Player) event.getDamager());
            if(ItemUtils.isAirOrNull(player.getItemInHand())) return;
            if(player.getInventory().getItemInHand().getType() != Material.GOLD_SWORD) return;

            CacheStorage cacheStorage = CacheStorage.getCacheStorage();
            if(cacheStorage.isCached(player)) {
                PlayerCache playerCache = cacheStorage.getPlayerCache(player);
                if(playerCache.hasBeenAmountOfTimeInSeconds(15)) {
                    cacheStorage.removePlayerFromCache(player);
                    return;
                }
                playerCache.setLastKilledInMs(System.currentTimeMillis());
                playerCache.addMobsKilled(1);
                GrindingSword grindingSword = playerCache.getGrindingSword();
                grindingSword.getEnchantLevelsMap().forEach(((enchant, integer) -> {
                    if(grindingSword.getEnchantLevel(enchant) > 0) enchant.runStackedMobDeathEvent(event, integer);
                }));
                return;
            }

            ItemStack itemStack = player.getItemInHand();
            if(!GrindingSwordAPI.isGrindingSword(itemStack)) return;
            GrindingSword grindingSword = new GrindingSword(itemStack);
            cacheStorage.putPlayerInCache(player, grindingSword);
        }
    }
}
