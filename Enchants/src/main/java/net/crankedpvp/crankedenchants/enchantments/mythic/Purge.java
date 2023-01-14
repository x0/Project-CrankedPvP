package net.crankedpvp.crankedenchants.enchantments.mythic;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.potion.PotionEffectType;

public class Purge extends WeaponDamageEventEnchant {

    //TODO: probs gotta use the potion effect util for this one

    @ConfigValue
    private double procChance = 0.005;

    public Purge() {
        super("Purge", EnchantTier.MYTHIC, 4, GearType.SWORD, "Has a chance to smite your enemy removing", "their buffs.");
    }

    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, LivingEntity victim, Player attacker, int enchantLevel) {
        if (Math.random() < this.procChance) {
            victim.getWorld().strikeLightningEffect(victim.getLocation());
            victim.removePotionEffect(PotionEffectType.DAMAGE_RESISTANCE);
        }
    }
}
