package net.crankedpvp.crankedenchants.enchantments.unique;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorIncomingPVPDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.EnchantType;
import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class Curse extends ArmorIncomingPVPDamageEventEnchant {

    @ConfigValue
    private double procChance = 0.4;
    @ConfigValue
    private int cooldown = 50;

    public Curse() {
        super("Curse", EnchantTier.UNIQUE, false, 5, EnchantType.CHESTPLATE, "Gives strength, slowness and resistance at low hp.");
    }

    @Override
    public void runIncomingDamageEvent(EntityDamageByEntityEvent event, Player victim, LivingEntity attacker, EnchantInfo enchantInfo) {
        if (victim.getHealth() > 6.0) return;
        if (super.isOnCooldown(victim)) return;
        if (Math.random() < procChance) {
            if (victim.hasPotionEffect(PotionEffectType.INCREASE_DAMAGE))
            PotionEffectUtils.addPotionEffect(victim, PotionEffectType.INCREASE_DAMAGE, 2, "Curse", enchantInfo.getLevel());
            if (!victim.hasPotionEffect(PotionEffectType.DAMAGE_RESISTANCE))
                PotionEffectUtils.addPotionEffect(victim, PotionEffectType.DAMAGE_RESISTANCE, 2, "Curse", enchantInfo.getLevel());
            super.registerCooldown(victim, cooldown);
        }
    }
}
