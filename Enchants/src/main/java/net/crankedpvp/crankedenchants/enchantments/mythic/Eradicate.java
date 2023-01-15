package net.crankedpvp.crankedenchants.enchantments.mythic;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class Eradicate extends WeaponDamageEventEnchant {

    @ConfigValue
    private double procChance = 0.04;

    @ConfigValue
    private double damageBuff = 65;

    public Eradicate() {
        super("Eradicate", EnchantTier.MYTHIC, 3, GearType.WEAPON, "When you get a critical hit, there is", "a chance to deal 1.65x damage.");
    }


    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, LivingEntity victim, Player attacker, int enchantLevel) {
        if (!isCritical(attacker)) return;
        if (Math.random() < this.procChance * enchantLevel) {
            super.getDamageHandler().increaseDamage(this.damageBuff, event, this.getName());
        }
    }

    public boolean isCritical(Player p) {
        return (p.getVelocity().getY() + 0.0784000015258789) <= 0;
    }
}
