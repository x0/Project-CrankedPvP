package net.crankedpvp.crankedenchants.enchantments.mythic;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorOutgoingPVPDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class Unholy extends ArmorOutgoingPVPDamageEventEnchant {

    @ConfigValue
    private double procChance = 0.01;
    @ConfigValue
    private int duration = 3;
    @ConfigValue
    private int weaknessAmplifier = 0;

    public Unholy() {
        super("Unholy", EnchantTier.MYTHIC, false, 5, GearType.ARMOR, "Has a chance to deal weakness to", "your enemy.");
    }

    @Override
    public void runOutgoingDamageEvent(EntityDamageByEntityEvent event, Player attacker, LivingEntity victim, EnchantInfo enchantInfo) {
        if (Math.random() < this.procChance * enchantInfo.getLevel()) {
            PotionEffectUtils.addPotionEffect(attacker, PotionEffectType.WEAKNESS, this.weaknessAmplifier, this.getID() + "weakness", duration);

        }
    }

}
