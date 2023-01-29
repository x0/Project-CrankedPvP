package net.crankedpvp.crankedenchants.enchantments.cursed;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.cache.enchantscache.EqualizerCache;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorIncomingPVPDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedenchants.utils.CacheUtils;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class Equalizer extends ArmorIncomingPVPDamageEventEnchant {

    @ConfigValue
    private final double damageReduction = 20;

    public Equalizer() {
        super("Equalizer", EnchantTier.CURSED, true, 4, GearType.ARMOR, "If more than 3 enemies hit you in a", "short period of time, you will receive", "a reduced amount of incoming damage", "for a period of time.");
    }

    @Override
    public void runIncomingDamageEvent(EntityDamageByEntityEvent event, Player victim, LivingEntity attacker, EnchantInfo enchantInfo) {
        if (!(attacker instanceof Player)) return;

        Player attackerPlayer = ((Player) attacker);
        EqualizerCache equalizerCache = CacheUtils.getEqualizerCache(victim);

        equalizerCache.addPlayerToList(attackerPlayer);

        if (!equalizerCache.isStillActive()) {
            equalizerCache.updateHitTime();
            equalizerCache.clearPlayers();
            return;
        }

        if (equalizerCache.getAmountOfPlayers() > 3) {
            super.getDamageHandler().reduceDamage(this.damageReduction, event, this.getName());
        }
    }
}
