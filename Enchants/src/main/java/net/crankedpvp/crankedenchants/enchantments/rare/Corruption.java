package net.crankedpvp.crankedenchants.enchantments.rare;

import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class Corruption extends WeaponDamageEventEnchant {


    public Corruption() {
        super("Corruption", EnchantTier.RARE, 5, GearType.AXE, "Has a chance to give weakness and bleeding", "effect to your enemies.");
    }

    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, LivingEntity victim, Player attacker, int enchantLevel) {
        //TODO: needs to be coded
    }
}
