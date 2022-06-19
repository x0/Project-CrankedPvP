package net.crankedpvp.crankedenchants.enchantments.unique;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.EnchantType;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class Ravenous extends WeaponDamageEventEnchant {

    @ConfigValue
    private double procChance = 0.05;

    public Ravenous() {
        super("Ravenous", EnchantTier.UNIQUE, 4, EnchantType.AXE, "A chance to regain hunger.");
    }

    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, LivingEntity victim, Player attacker, EnchantedItemBuilder enchantedItemBuilder) {
        if (Math.random() < procChance * enchantedItemBuilder.getEnchantmentLevel(this) && attacker.getFoodLevel() < 20) {
            attacker.setFoodLevel(attacker.getFoodLevel() + 1);
        }
    }
}
