package net.crankedpvp.crankedenchants.enchantments.common;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorIncomingPVPDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorPlayerDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;

public class ArrowDeflect extends ArmorPlayerDamageEventEnchant {

    @ConfigValue
    private double procChance = 0.08;

    public ArrowDeflect() {
        super("Arrow Deflect", EnchantTier.COMMON, false, 5, GearType.ARMOR, "Chance to prevent you form being", "attack by arrows.");
    }

    @Override
    public void runOnDamage(EntityDamageEvent event, Player player, EnchantInfo enchantInfo) {
        if (event.getCause() != EntityDamageEvent.DamageCause.PROJECTILE) return;
        if (Math.random() < this.procChance) {
            event.setCancelled(true);
        }
    }
}
