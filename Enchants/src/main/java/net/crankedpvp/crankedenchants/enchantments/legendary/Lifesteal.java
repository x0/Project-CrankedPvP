package net.crankedpvp.crankedenchants.enchantments.legendary;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import net.crankedpvp.crankedenchants.utils.PVPUtils;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;

public class Lifesteal extends WeaponDamageEventEnchant {

    @ConfigValue
    private double procChance = 0.01;
    @ConfigValue
    private int cooldown = 15;

    public Lifesteal() {
        super("Lifesteal", EnchantTier.LEGENDARY, 5, GearType.SWORD, "Has a chance of regaining health when", "attacking a player");
    }

    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, LivingEntity victim, Player attacker, EnchantedItemBuilder enchantedItemBuilder) {
        if (super.isOnCooldown(attacker)) return;

        if (Math.random() < procChance * enchantedItemBuilder.getEnchantmentLevel(this)) {
            PVPUtils.healPlayer(attacker, (int) event.getDamage(EntityDamageEvent.DamageModifier.BASE));
            super.registerCooldown(attacker, cooldown);
        }
    }
}
