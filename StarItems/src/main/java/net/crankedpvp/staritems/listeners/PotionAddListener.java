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
        if(Objects.equals(StarItemsAPI.getStarItemFromCache(player), StarItemsPlugin.getInstance().getStarItemManager().getStarItemFromID("blurredsoaker"))) {
            if(!player.getLocation().getBlock().isLiquid()) return;
            if (PotionEffectUtils.getDebuffsList().contains(event.getEffect().getType()))
                event.setCancelled(true);
        }

        if (Objects.equals(StarItemsAPI.getStarItemFromCache(player), StarItemsPlugin.getInstance().getStarItemManager().getStarItemFromID("deterioratedgolem"))) {
            if (PotionEffectUtils.getDebuffsList().contains(event.getEffect().getType()))
                event.setCancelled(true);
        }

        if (Objects.equals(StarItemsAPI.getStarItemFromCache(player), StarItemsPlugin.getInstance().getStarItemManager().getStarItemFromID("modernblindfold"))) {
            if(event.getEffect().getType() != PotionEffectType.BLINDNESS) return;
            event.setCancelled(true);
        }
    }

}
