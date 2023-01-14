package net.crankedpvp.crankedenchants.enchantments.legendary;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.cache.enchantscache.DiminishCache;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorIncomingPVPDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedenchants.utils.EnchantUtils;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;

public class Diminish extends ArmorIncomingPVPDamageEventEnchant {

    @ConfigValue
    private double procChance = 0.0015;

    public Diminish() {
        super("Diminish", EnchantTier.LEGENDARY, false, 6, GearType.CHESTPLATE, "When this effect procs, the next", "attack dealt to you cannot deal more", "than the total amount of damage / 2", "you took from the previous attack.");
    }

    @Override
    public void runIncomingDamageEvent(EntityDamageByEntityEvent event, Player victim, LivingEntity attacker, EnchantInfo enchantInfo) {
        DiminishCache diminishCache = EnchantUtils.getDiminishLastAttackCache(victim);

        if (diminishCache.getLastDamage() != -1.0) {
            final double maxDmg = diminishCache.getLastDamage();
            if (event.getDamage(EntityDamageEvent.DamageModifier.BASE) > maxDmg) {
                event.setDamage(maxDmg);
                diminishCache.setLastDamage(-1.0);
                return;
            }
        }

        if (Math.random() < procChance * enchantInfo.getLevel()) {
            diminishCache.setLastDamage(event.getDamage(EntityDamageEvent.DamageModifier.BASE));
        }
    }
}
