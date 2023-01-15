package net.crankedpvp.crankedenchants.oldenchantments.legendary;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.cache.enchantscache.AegisCache;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorIncomingPVPDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedenchants.utils.CacheUtils;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class Aegis extends ArmorIncomingPVPDamageEventEnchant {

    public Aegis() {
        super("Aegis", EnchantTier.LEGENDARY, false, 6, GearType.CHESTPLATE, "If you are taking damage from more than (8-level) enemies in a short period,", "the damage from any additional players beyond that initial group", "will be halved.");
    }

    @ConfigValue
    private final double damageReduction = 5;



    @Override
    public void runIncomingDamageEvent(EntityDamageByEntityEvent event, Player victim, LivingEntity attacker, EnchantInfo enchantInfo) {
        if (!(attacker instanceof Player)) return;

        Player attackerPlayer = ((Player) attacker);
        AegisCache aegisCache = CacheUtils.getAegisCache(victim);

        aegisCache.addPlayerToList(attackerPlayer);

        if (!aegisCache.isStillActive()) {
            aegisCache.updateHitTime();
            aegisCache.clearPlayers();
            return;
        }

        if (aegisCache.getAmountOfPlayers() >= 8 - enchantInfo.getLevel()) {
            //super.getDamageHandler().reduceDamage(aegisCache.getAmountOfPlayers() * damageReduction, event, this.getName());
            super.getDamageHandler().reduceDamage(damageReduction, event, this.getName());
        }
    }
}
