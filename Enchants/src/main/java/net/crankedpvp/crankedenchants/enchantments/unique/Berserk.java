package net.crankedpvp.crankedenchants.enchantments.unique;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.EnchantType;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.potion.PotionEffectType;

public class Berserk extends WeaponDamageEventEnchant {

    @ConfigValue
    private double procChance = 0.03;

    public Berserk() {
        super("Berserk", EnchantTier.UNIQUE, 5, EnchantType.AXE, "A chance of strength and mining fatigue.");
    }

    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, LivingEntity victim, Player attacker, EnchantedItemBuilder enchantedItemBuilder) {
        if (!(victim instanceof Player)) return;
        if (Math.random() < procChance * enchantedItemBuilder.getEnchantmentLevel(this)) {
            if (!attacker.hasPotionEffect(PotionEffectType.INCREASE_DAMAGE))
                PotionEffectUtils.addPotionEffect(attacker, PotionEffectType.INCREASE_DAMAGE, 1, "berserk", enchantedItemBuilder.getEnchantmentLevel(this) * 20);

            //attacker.addPotionEffect(new PotionEffect(PotionEffectType.INCREASE_DAMAGE, enchantedItemBuilder.getEnchantmentLevel(this) * 20, 1));
        }
    }
}
