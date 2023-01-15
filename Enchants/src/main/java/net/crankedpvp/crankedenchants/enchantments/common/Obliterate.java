package net.crankedpvp.crankedenchants.enchantments.common;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class Obliterate extends WeaponDamageEventEnchant {

    @ConfigValue
    private double procChance = 0.1;

    public Obliterate() {
        super("Obliterate", EnchantTier.COMMON, 5, GearType.AXE, "&fChance to give extreme knockback", "&fto your enemy.");
    }

    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, LivingEntity victim, Player attacker, int level) {
        if (Math.random() < procChance * level) {
            victim.setVelocity(attacker.getLocation().getDirection().multiply(6));
        }
    }
}
