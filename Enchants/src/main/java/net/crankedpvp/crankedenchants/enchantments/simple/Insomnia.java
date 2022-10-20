package net.crankedpvp.crankedenchants.enchantments.simple;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enchantstruct.interfaces.SlownessEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.EnchantType;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.potion.PotionEffectType;

public class Insomnia extends WeaponDamageEventEnchant implements SlownessEnchant {

    @ConfigValue
    private double procChance = 0.006;

    public Insomnia() {
        super("Insomnia", EnchantTier.SIMPLE, 7, EnchantType.SWORD, "Chance to proc slowness, mining fatigue", "and confusion against other", "players.");
    }

    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, LivingEntity victim, Player attacker, EnchantedItemBuilder enchantedItemBuilder) {
        if(!(victim instanceof Player))return;
        if (Math.random() < procChance * enchantedItemBuilder.getEnchantmentLevel(this)) {
            Player victim2 = (Player) victim;
            PotionEffectUtils.addPotionEffect(victim2, PotionEffectType.SLOW, 0, "insomnia_slow", 80);
            PotionEffectUtils.addPotionEffect(victim2, PotionEffectType.SLOW, 0, "insomnia_slowdigging", 80);
            PotionEffectUtils.addPotionEffect(victim2, PotionEffectType.SLOW, 0, "insomnia_confusion", 80);

            //victim.addPotionEffect(new PotionEffect(PotionEffectType.SLOW, 80, 0, true));
            //victim.addPotionEffect(new PotionEffect(PotionEffectType.SLOW_DIGGING, 80, 0, true));
            //victim.addPotionEffect(new PotionEffect(PotionEffectType.CONFUSION, 80, 0, true));
        }
    }
}
