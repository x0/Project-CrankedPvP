package net.crankedpvp.crankedenchants.enchantments.rare;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorIncomingPVPDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.potion.PotionEffect;

public class Fearless extends ArmorIncomingPVPDamageEventEnchant {

    @ConfigValue
    private double procChance = 0.006;

    public Fearless() {
        super("Fearless", EnchantTier.RARE, true, 5, GearType.ARMOR, "Chance to dispel all debuffs when you", "take damage.");
    }

    @Override
    public void runIncomingDamageEvent(EntityDamageByEntityEvent event, Player victim, LivingEntity attacker, EnchantInfo enchantInfo) {
        if (Math.random() < (this.procChance * enchantInfo.getLevel())) {
            for (PotionEffect potionEffect : attacker.getActivePotionEffects()) {
                if (PotionEffectUtils.getDebuffsList().contains(potionEffect.getType()))
                    attacker.removePotionEffect(potionEffect.getType());
            }
        }
    }
}
