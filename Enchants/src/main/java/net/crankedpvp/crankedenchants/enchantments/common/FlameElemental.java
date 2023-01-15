package net.crankedpvp.crankedenchants.enchantments.common;

import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorIncomingPVPDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import org.bukkit.Sound;
import org.bukkit.entity.Creature;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class FlameElemental extends ArmorIncomingPVPDamageEventEnchant {

    //TODO: improve blaze AI

    public FlameElemental() {
        super("Flame Elemental", EnchantTier.COMMON,false,  10, GearType.ARMOR, "&fChance to spawn blazes that attack", "&fyour target.");
    }

    @Override
    public void runIncomingDamageEvent(EntityDamageByEntityEvent event, Player victim, LivingEntity attacker, EnchantInfo enchantInfo) {
        if (super.isOnCooldown(victim)) return;

        if (Math.random() < 0.03) {
            victim.playSound(victim.getLocation(), Sound.BLAZE_BREATH, 1.0F, 0.5F);

            for (int i = 0; i < 3; i++) {
                Creature blaze = (Creature) victim.getWorld().spawnEntity(victim.getLocation(), EntityType.BLAZE);
                blaze.setTarget(attacker);
            }

            super.registerCooldown(victim, 200);
        }
    }
}
