package net.crankedpvp.crankedarmor.listeners;

import net.crankedpvp.crankedarmor.struct.cache.ArmorSetCache;
import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import net.crankedpvp.crankedutils.utils.cache.CacheManager;
import lombok.AllArgsConstructor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PotionEffectAddEvent;

@AllArgsConstructor
public class WinePlayerListeners implements Listener {

    @EventHandler
    public void onPotionEffectInKothSet(PotionEffectAddEvent event) {
        if (!(event.getEntity() instanceof Player)) return;
        Player player = ((Player) event.getEntity());
        ArmorSetCache cache = (ArmorSetCache) CacheManager.getInstance().getCachedPlayer(player).getCache("armor_set");

        if (cache == null) return;

        if (!cache.hasFullArmorSet()) return;
        if (cache.getCurrentArmorSet().getID().equals("koth")) {
            if (PotionEffectUtils.getDebuffsList().contains(event.getEffect().getType()))
                event.setCancelled(true);
        }
    }
}
