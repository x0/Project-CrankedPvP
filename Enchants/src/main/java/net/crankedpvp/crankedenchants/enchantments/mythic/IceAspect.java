package net.crankedpvp.crankedenchants.enchantments.mythic;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enchantstruct.interfaces.SlownessEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class IceAspect extends WeaponDamageEventEnchant implements SlownessEnchant {

    @ConfigValue
    private double procChance = 0.003;
    @ConfigValue
    private int slownessAmplifier = 1;
    @ConfigValue
    private int duration = 30;

    public IceAspect() {
        super("Ice Aspect", EnchantTier.MYTHIC, 3, GearType.SWORD, "A chance of causing the slowness", "effect to your enemy.");
    }

    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, LivingEntity victim, Player attacker, int enchantLevel) {
        if (Math.random() < this.procChance * enchantLevel) {
            victim.addPotionEffect(new PotionEffect(PotionEffectType.SLOW, this.duration, this.slownessAmplifier, true));
        }
    }
}
