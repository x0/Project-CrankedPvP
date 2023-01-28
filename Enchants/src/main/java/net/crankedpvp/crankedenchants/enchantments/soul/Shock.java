package net.crankedpvp.crankedenchants.enchantments.soul;

import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class Shock extends WeaponDamageEventEnchant {

    public Shock() {
        super("Shock", EnchantTier.SOUL, 4, GearType.WEAPON, "Raises down an electric shock on your", "opponent, stunning and damaging them.");
    }

    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, LivingEntity victim, Player attacker, int enchantLevel) {

    }
}
