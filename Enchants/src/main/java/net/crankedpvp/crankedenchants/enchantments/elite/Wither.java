package net.crankedpvp.crankedenchants.enchantments.elite;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorIncomingPVPDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.EnchantType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class Wither extends ArmorIncomingPVPDamageEventEnchant {

    @ConfigValue
    private double procChance = 0.008;
    @ConfigValue
    private int duration = 3;
    @ConfigValue
    private int witherAmplifier = 0;

    public Wither() {
        super("Wither", EnchantTier.ELITE, false, 5, EnchantType.ARMOR, "A chance to give the wither effect.");
    }

    @Override
    public void runIncomingDamageEvent(EntityDamageByEntityEvent event, Player victim, LivingEntity attacker, EnchantInfo enchantInfo) {
        if (Math.random() < procChance * enchantInfo.getLevel()) {
            attacker.addPotionEffect(new PotionEffect(PotionEffectType.WITHER, duration * 20, witherAmplifier, true));
        }
    }
}
