package net.crankedpvp.crankedenchants.enchantments.unique;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorIncomingPVPDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.EnchantType;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.IronGolem;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.util.Vector;

public class Ragdoll extends ArmorIncomingPVPDamageEventEnchant {

    @ConfigValue
    private double procChance = 0.05;

    public Ragdoll() {
        super("Ragdoll", EnchantTier.UNIQUE, false, 4, EnchantType.ARMOR, "Whenever you take damage you are pushed far back.");
    }

    @Override
    public void runIncomingDamageEvent(EntityDamageByEntityEvent event, Player victim, LivingEntity attacker, EnchantInfo enchantInfo) {
        if (attacker instanceof IronGolem) return;
        if (Math.random() < procChance * enchantInfo.getLevel()) {
            pushAwayEntity(attacker, victim, 1.5 + 0.5 * enchantInfo.getLevel());
        }
    }

    public void pushAwayEntity(final LivingEntity center, final Entity entity, final double speed) {
        pushAwayEntity(center.getLocation(), entity, speed);
    }

    public void pushAwayEntity(final Location center, final Entity entity, final double speed) {
        final Vector unitVector = entity.getLocation().toVector().subtract(center.toVector());
        if (unitVector.length() != 0.0) {
            unitVector.normalize();
        }
        entity.setVelocity(unitVector.multiply(speed));
    }
}
