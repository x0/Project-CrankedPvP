package net.crankedpvp.crankedenchants.enchantments.legendary;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponIncomingDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.EnchantType;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

import java.util.concurrent.ThreadLocalRandom;

public class Inversion extends WeaponIncomingDamageEventEnchant {

    @ConfigValue
    private double procChance = 0.035;

    public Inversion() {
        super("Inversion", EnchantTier.LEGENDARY, 4, EnchantType.SWORD, "Damage dealt to you has a % chance to be blocked", "and heal you for 1-3 HP instead.");
    }

    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, Player victim, LivingEntity attacker, EnchantedItemBuilder enchantedItemBuilder) {
        if (Math.random() < procChance * enchantedItemBuilder.getEnchantmentLevel(this)) {
            super.getDamageHandler().cancelDamage(event, this.getName());
            super.getDamageHandler().healEntity(victim, ThreadLocalRandom.current().nextInt(1, 4), this.getName());
        }
    }
}
