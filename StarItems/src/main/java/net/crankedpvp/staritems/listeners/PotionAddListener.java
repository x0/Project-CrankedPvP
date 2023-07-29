package net.crankedpvp.staritems.listeners;

import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import net.crankedpvp.staritems.StarItemsAPI;
import net.crankedpvp.staritems.StarItemsPlugin;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PotionEffectAddEvent;
import org.bukkit.potion.PotionEffectType;

import java.util.Objects;

public class PotionAddListener implements Listener {


    @EventHandler
    public void onPotionEffectWithBlurredSoaker(PotionEffectAddEvent event) {
        if (!(event.getEntity() instanceof Player)) return;
        Player player = ((Player) event.getEntity());
        if (StarItemsAPI.getStarItemFromCache(player) == null) return;
        if(Objects.requireNonNull(StarItemsAPI.getStarItemFromCache(player)).contains(StarItemsPlugin.getInstance().getStarItemManager().getStarItemFromID("blurredsoaker"))) {
            if(!player.getLocation().getBlock().isLiquid()) return;
            if (PotionEffectUtils.getDebuffsList().contains(event.getEffect().getType()))
                event.setCancelled(true);
        }

        if(Objects.requireNonNull(StarItemsAPI.getStarItemFromCache(player)).contains(StarItemsPlugin.getInstance().getStarItemManager().getStarItemFromID("angelboots"))) {
            if (PotionEffectUtils.getDebuffsList().contains(event.getEffect().getType()))
                event.setCancelled(true);
        }

        /*
        if (Objects.requireNonNull(StarItemsAPI.getStarItemFromCache(player)).contains(StarItemsPlugin.getInstance().getStarItemManager().getStarItemFromID("detioratedgolem"))) {
            if (PotionEffectUtils.getDebuffsList().contains(event.getEffect().getType()))
                event.setCancelled(true);
        }
         */

        if (Objects.requireNonNull(StarItemsAPI.getStarItemFromCache(player)).contains(StarItemsPlugin.getInstance().getStarItemManager().getStarItemFromID("blackoutblindfold"))) {
            if(player.hasPotionEffect(PotionEffectType.BLINDNESS))
                player.removePotionEffect(PotionEffectType.BLINDNESS);
            if(event.getEffect().getType() != PotionEffectType.BLINDNESS) return;
            event.setCancelled(true);
        }
    }

}
