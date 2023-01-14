package net.crankedpvp.crankedenchants.enchantments.mythic;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class Bloodthirsty extends WeaponDamageEventEnchant {

    @ConfigValue
    private double procChance = 0.025;
    @ConfigValue
    private int cooldown = 10;
    @ConfigValue
    private int healAmount = 2;

    public Bloodthirsty() {
        super("Bloodthirsty", EnchantTier.MYTHIC, 5, GearType.AXE, "Chance of regaining health when", "attacking a player.");
    }

    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, LivingEntity victim, Player attacker, int enchantLevel) {
        if (super.isOnCooldown(attacker)) return;

        if (Math.random() < this.procChance * enchantLevel) {
            super.getDamageHandler().healEntity(attacker, this.healAmount, this.getName());
            super.registerCooldown(attacker, this.cooldown);
        }
    }
}
