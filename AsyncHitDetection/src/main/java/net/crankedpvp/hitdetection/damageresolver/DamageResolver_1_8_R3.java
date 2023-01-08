package net.crankedpvp.hitdetection.damageresolver;

import net.minecraft.server.v1_8_R3.GenericAttributes;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftPlayer;
import org.bukkit.entity.Damageable;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

class DamageResolver_1_8_R3 implements DamageResolver {

	private final boolean USE_CRITS;
	private final double CRIT_DAMAGE;

	DamageResolver_1_8_R3(boolean useCrits, double critDamage) {
		USE_CRITS = useCrits;
		CRIT_DAMAGE = critDamage;
	}

	@Override
	public double getDamage(Player damager, Damageable entity) {
		double damage = ((CraftPlayer)damager).getHandle().getAttributeInstance(GenericAttributes.ATTACK_DAMAGE).getValue();
		if(!USE_CRITS) return damage;
		if(!((Entity)damager).isOnGround()) return damage;
		if(damager.getVelocity().getY() < 0) return damage;
		if(damager.isSprinting()) return damage;
		return damage * CRIT_DAMAGE;
	}

}
