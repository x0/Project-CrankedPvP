package net.crankedpvp.crankedenchants.enchantments.simple;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.EnchantType;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class ThunderingBlow extends WeaponDamageEventEnchant {

    @ConfigValue
    private double procChance = 0.06;

    public ThunderingBlow() {
        super("Thundering Blow", EnchantTier.SIMPLE, 3, EnchantType.SWORD, "&fChance to smite ur victim", "during combat.");
    }

    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, LivingEntity victim, Player attacker, EnchantedItemBuilder enchantedItemBuilder) {
        if (Math.random() < procChance) {
            victim.getWorld().strikeLightningEffect(victim.getLocation());
            victim.setHealth(victim.getHealth() - enchantedItemBuilder.getEnchantmentLevel(this));
        }
    }
}
