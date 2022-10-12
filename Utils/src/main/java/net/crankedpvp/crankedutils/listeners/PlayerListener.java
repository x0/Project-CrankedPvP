package net.crankedpvp.crankedutils.listeners;

import net.crankedpvp.crankedutils.CrankedUtils;
import net.crankedpvp.crankedutils.potion.CrankedPotionPlayer;
import net.crankedpvp.crankedutils.potion.PotionCache;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PotionEffectExpireEvent;
import org.bukkit.event.player.PlayerKickEvent;
import org.bukkit.event.player.PlayerPickupItemEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.potion.PotionEffect;

public class PlayerListener implements Listener {


    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onPlayerPickup(PlayerPickupItemEvent event) {
        long time;
        if (event.getItem().hasMetadata("protectedItem") && ((time = event.getItem().getMetadata("protectedItem").get(0).asLong()) == -1L || time > System.currentTimeMillis()) && !event.getItem().getMetadata("protectedOwner").get(0).asString().equals(event.getPlayer().getUniqueId().toString())) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onExpire(PotionEffectExpireEvent event) {
        if (!(event.getEntity() instanceof Player)) return;
        CrankedPotionPlayer crankedPotionPlayer =CrankedUtils.getInstance().getPotionManager().getCrankedPotionPlayer(event.getEntity().getUniqueId());
        PotionCache potionCache = crankedPotionPlayer.getPotionCacheOfHighestLevel(event.getEffect().getType());
        if (potionCache != null) {
            ((Player) event).getPlayer().addPotionEffect(new PotionEffect(potionCache.getType(), potionCache.getDuration(), potionCache.getLevel()));
        }
    }

    @EventHandler
    public void onLogout(PlayerQuitEvent event) {
        CrankedPotionPlayer crankedPotionPlayer =CrankedUtils.getInstance().getPotionManager().getCrankedPotionPlayer(event.getPlayer().getUniqueId());
        crankedPotionPlayer.clearEffects();
    }

    @EventHandler
    public void onKick(PlayerKickEvent event) {
        CrankedPotionPlayer crankedPotionPlayer =CrankedUtils.getInstance().getPotionManager().getCrankedPotionPlayer(event.getPlayer().getUniqueId());
        crankedPotionPlayer.clearEffects();
    }


}
