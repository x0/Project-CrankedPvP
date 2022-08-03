package net.crankedpvp.crankedarmor.listeners;

import net.crankedpvp.crankedarmor.CrankedArmorAPI;
import net.crankedpvp.crankedarmor.struct.cache.ArmorSetCache;
import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import net.crankedpvp.crankedutils.utils.cache.CacheManager;
import lombok.AllArgsConstructor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PotionEffectAddEvent;

@AllArgsConstructor
public class KothSetListener implements Listener {

    @EventHandler
    public void onPotionEffectInKothSet(PotionEffectAddEvent event) {
        if (!(event.getEntity() instanceof Player)) return;
        Player player = ((Player) event.getEntity());
        if (CrankedArmorAPI.getCurrentArmorSet(player) != null && CrankedArmorAPI.getCurrentArmorSet(player).getID().equals("koth")) {
            if (PotionEffectUtils.getDebuffsList().contains(event.getEffect().getType()))
                event.setCancelled(true);
        }
    }
}
