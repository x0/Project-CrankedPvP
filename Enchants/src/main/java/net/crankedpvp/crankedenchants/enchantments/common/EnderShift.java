package net.crankedpvp.crankedenchants.enchantments.common;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorIncomingPVPDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import org.bukkit.Sound;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class EnderShift extends ArmorIncomingPVPDamageEventEnchant {

    @ConfigValue
    private double procChance = 0.4;

    public EnderShift() {
        super("Ender Shift", EnchantTier.COMMON, false, 3, GearType.BOOTS_AND_HELMET, "&fGives speed and health boost when on low health", "&ffor a temporary amount of time.");
    }

    @Override
    public void runIncomingDamageEvent(EntityDamageByEntityEvent event, Player victim, LivingEntity attacker, EnchantInfo enchantInfo) {
        if (victim.getHealth() - event.getFinalDamage() > 3) return;
        if (super.isOnCooldown(victim)) return;

        if (Math.random() < this.procChance) {
            super.getDamageHandler().cancelDamage(event, this.getName());
            victim.playSound(victim.getLocation(), Sound.ENDERDRAGON_GROWL, 1.0F, 0.5F);

            PotionEffectUtils.addPotionEffect(victim, PotionEffectType.SPEED, enchantInfo.getLevel() + 1, this.getID(), enchantInfo.getLevel() + 1);

            victim.addPotionEffect(new PotionEffect(PotionEffectType.ABSORPTION, enchantInfo.getLevel() * 20, enchantInfo.getLevel() + 2, true));
            super.registerCooldown(victim, 70);
        }
    }
}
