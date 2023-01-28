package net.crankedpvp.crankedenchants.enchantments.soul;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class Lockdown extends WeaponDamageEventEnchant {

    @ConfigValue
    private double procChance = 0.1;

    public Lockdown() {
        super("Lockdown", EnchantTier.SOUL, 4, GearType.WEAPON, "Chance to block your opponenet's active", "pets for a limited time. Active Soul", "enchantment.");
    }

    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, LivingEntity victim, Player attacker, int enchantLevel) {
        if (Math.random() < procChance) {
            //TODO: cancel pets
        }
    }
}
