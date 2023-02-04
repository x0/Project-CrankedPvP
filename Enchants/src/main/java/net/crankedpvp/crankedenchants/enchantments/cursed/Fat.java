package net.crankedpvp.crankedenchants.enchantments.cursed;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorIncomingPVPDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.potion.PotionEffectType;

public class Fat extends ArmorIncomingPVPDamageEventEnchant {

    @ConfigValue
    private double procChance = 0.075;
    @ConfigValue
    private int cooldown = 60;

    public Fat() {
        super("Fat", EnchantTier.CURSED, false, 6, GearType.CHESTPLATE, "Gain a chance to receive absorption", "hearts when under health boost hearts.");
    }

    @Override
    public void runIncomingDamageEvent(EntityDamageByEntityEvent event, Player victim, LivingEntity attacker, EnchantInfo enchantInfo) {
        if (super.isOnCooldown(victim)) return;

        if (Math.random() < (this.procChance * enchantInfo.getLevel()) && (victim.getMaxHealth() > 20) && victim.getHealth() < 20) {
            PotionEffectUtils.addPotionEffect(victim, PotionEffectType.ABSORPTION, enchantInfo.getLevel(),this.getID(), enchantInfo.getLevel());
            super.registerCooldown(victim, (this.cooldown * 20L));
        }
    }
}
