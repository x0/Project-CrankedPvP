package net.crankedpvp.crankedenchants.enchantments.cursed;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class Enforcer extends WeaponDamageEventEnchant {

    @ConfigValue
    private double healthToActivate = 6;
    @ConfigValue
    private double damageIncrease = 20;


    public Enforcer() {
        super("Enforcer", EnchantTier.CURSED, 5, GearType.AXE, "Deal more damage to your opponent when", "you are on low health.");
    }

    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, LivingEntity victim, Player attacker, int enchantLevel) {
        if (attacker.getHealth() > this.healthToActivate) return;

        super.getDamageHandler().increaseDamage(this.damageIncrease, event, this.getName());
    }
}
