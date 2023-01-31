package net.crankedpvp.crankedenchants.enchantments.rare;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorIncomingPVPDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.util.Vector;

public class RocketEscape extends ArmorIncomingPVPDamageEventEnchant {

    @ConfigValue
    private double procChance = 0.2;
    @ConfigValue
    private int cooldown = 150;

    public RocketEscape() {
        super("Rocket Escape", EnchantTier.RARE, false, 3, GearType.BOOTS, "Chance to blast off into the air", "at low health.");
    }

    @Override
    public void runIncomingDamageEvent(EntityDamageByEntityEvent event, Player victim, LivingEntity attacker, EnchantInfo enchantInfo) {
        if (victim.getHealth() - event.getFinalDamage() > 2) return;
        if (super.isOnCooldown(victim)) return;

        if (Math.random() < procChance * enchantInfo.getLevel()) {
            super.getDamageHandler().cancelDamage(event, this.getID());
            victim.setVelocity(new Vector(0, (enchantInfo.getLevel() + 2) * 2, 0));
            super.registerCooldown(victim, cooldown);
        }
    }
}
