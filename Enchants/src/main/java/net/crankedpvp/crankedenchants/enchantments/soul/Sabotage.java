package net.crankedpvp.crankedenchants.enchantments.soul;

import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class Sabotage extends WeaponDamageEventEnchant {

    public Sabotage() {
        super("Sabotage", EnchantTier.SOUL, 5, GearType.SWORD, "Active soul enchantment. This gives", "you a chance to block an enemy players", "Rocket Escape, Fat, Phoenix, from", "activating.");
    }


    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, LivingEntity victim, Player attacker, int enchantLevel) {

    }
}
