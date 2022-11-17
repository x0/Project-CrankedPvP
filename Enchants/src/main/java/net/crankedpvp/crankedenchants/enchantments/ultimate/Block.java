package net.crankedpvp.crankedenchants.enchantments.ultimate;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponIncomingDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import org.bukkit.Sound;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;

public class Block extends WeaponIncomingDamageEventEnchant {

    @ConfigValue
    private double procChance = 0.045;
    @ConfigValue
    private int cooldown = 10;
    @ConfigValue
    private int damageDecrease = 20;

    public Block() {
        super("Block", EnchantTier.ULTIMATE, 3, GearType.SWORD, "A chance to increase damage and redirect an attack.");
    }

    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, Player victim, LivingEntity attacker, int level) {
        if (super.isOnCooldown(victim)) return;

        if (Math.random() < this.procChance * level) {
            super.getDamageHandler().damage(attacker, event.getDamage(EntityDamageEvent.DamageModifier.BASE), this.getName());
            super.getDamageHandler().cancelDamage(event, this.getName());
            super.registerCooldown(victim, this.cooldown);
        }
    }
}
