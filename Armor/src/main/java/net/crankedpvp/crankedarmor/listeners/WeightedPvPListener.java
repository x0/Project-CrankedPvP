package net.crankedpvp.crankedarmor.listeners;

import net.crankedpvp.crankedarmor.language.Language;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedarmor.struct.cache.ArmorSetCache;
import net.crankedpvp.crankedutils.CrankedUtils;
import net.crankedpvp.crankedutils.interfaces.Weighable;
import net.crankedpvp.crankedutils.utils.DamageHandler;
import net.crankedpvp.crankedutils.utils.WorldGuardUtils;
import net.crankedpvp.crankedutils.utils.cache.CacheManager;
import org.bukkit.Bukkit;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;

import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class WeightedPvPListener implements Listener {
    private static final DamageHandler damageHandler = CrankedUtils.instance.getDamageHandler();


    @EventHandler(priority = EventPriority.LOW)
    public void onAttack(EntityDamageByEntityEvent event) {
        Entity attacker = event.getDamager();
        Entity attacked = event.getEntity();
        if (attacked instanceof Player && attacker instanceof Player) {
            Player pAttacked = ((Player) attacked).getPlayer();
            Player pAttacker = ((Player) attacker).getPlayer();
            if (!WorldGuardUtils.canPvPInRegion(pAttacked) || !WorldGuardUtils.canPvPInRegion(pAttacker)) return;
            ArmorSetCache cacheAttacker = (ArmorSetCache) CacheManager.getInstance().getCachedPlayer(pAttacker).getCache("armor_set");
            ArmorSetCache cacheAttacked = (ArmorSetCache) CacheManager.getInstance().getCachedPlayer(pAttacked).getCache("armor_set");
            if(cacheAttacker == null || cacheAttacked == null) return;
            if (cacheAttacker.getCurrentArmorSet() == null || cacheAttacked.getCurrentArmorSet() == null) return;
            if (cacheAttacker.getCurrentArmorSet() instanceof Weighable && cacheAttacked.getCurrentArmorSet() instanceof Weighable) {
                Weighable setAttacker = (Weighable) cacheAttacker.getCurrentArmorSet();
                Weighable setAttacked = (Weighable) cacheAttacked.getCurrentArmorSet();

                int weightAttacker = setAttacker.getWeight();
                int weightAttacked = setAttacked.getWeight();

                int weightDifference = weightAttacker - weightAttacked;
                double weightMultiplier = Double.parseDouble(Language.WEIGHTED_PVP_DAMAGE_MULTIPLIER.getValue());
                if (weightDifference < 0 && !Boolean.parseBoolean(Language.WEIGHTED_PVP_GO_BELOW_0.getValue())) {
                    weightDifference = 0;
                }

                damageHandler.increaseDamage(weightDifference*weightMultiplier, event, "Set Weight (" + weightDifference + " weight diff.)");
            }
        }
    }
}
