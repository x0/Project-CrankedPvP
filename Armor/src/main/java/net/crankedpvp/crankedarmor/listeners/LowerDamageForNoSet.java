package net.crankedpvp.crankedarmor.listeners;

import net.crankedpvp.crankedarmor.language.Language;
import net.crankedpvp.crankedarmor.struct.cache.ArmorSetCache;
import net.crankedpvp.crankedutils.CrankedUtils;
import net.crankedpvp.crankedutils.utils.DamageHandler;
import net.crankedpvp.crankedutils.utils.WorldGuardUtils;
import net.crankedpvp.crankedutils.utils.cache.CacheManager;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

import java.util.Arrays;

public class LowerDamageForNoSet implements Listener {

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

            if(hasFullSetEquipped(pAttacker)) {
                if (cacheAttacker == null || cacheAttacker.getCurrentArmorSet() == null) {
                    damageHandler.reduceDamage(Double.parseDouble(Language.NO_SET_DAMAGE_REDUCTION.getValue()), event, "Attacker Has No Set");
                }
            }

            if(hasFullSetEquipped(pAttacked)) {
                if (cacheAttacked == null || cacheAttacked.getCurrentArmorSet() == null) {
                    damageHandler.increaseDamage(Double.parseDouble(Language.NO_SET_DAMAGE_REDUCTION.getValue()), event, "Victim Has No Set");
                }
            }
        }
    }

    private boolean hasFullSetEquipped(Player player) {
        return Arrays.stream(player.getInventory().getArmorContents()).filter(itemStack -> !ItemUtils.isAirOrNull(itemStack)).count() == 4;
    }

}
