package net.crankedpvp.crankedenchants.enchantments.common;

import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorPlayerDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageEvent;

public class ExplosiveImmunity extends ArmorPlayerDamageEventEnchant {

    public ExplosiveImmunity() {
        super("Explosive Immunity", EnchantTier.COMMON, false,1, GearType.ARMOR, "&fWearer gains immunity to explosions.");
    }


    @Override
    public void runOnDamage(EntityDamageEvent event, Player player, EnchantInfo enchantInfo) {
        if (event.getCause() != EntityDamageEvent.DamageCause.BLOCK_EXPLOSION && event.getCause() != EntityDamageEvent.DamageCause.ENTITY_EXPLOSION) return;
        event.setCancelled(true);
    }
}
