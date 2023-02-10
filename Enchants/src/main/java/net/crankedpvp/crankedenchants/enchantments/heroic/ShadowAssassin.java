package net.crankedpvp.crankedenchants.enchantments.heroic;

import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enchantstruct.interfaces.HeroicEnchantment;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class ShadowAssassin extends WeaponDamageEventEnchant implements HeroicEnchantment {

    public ShadowAssassin() {
        super("Shadow Assassin", EnchantTier.HEROIC, 5, GearType.SWORD, "The closer you are to the enemy, the", "more damage you deal (up to 1.875x).", "Requires Assassin V enchant on item to", "apply.");
    }

    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, LivingEntity victim, Player attacker, int enchantLevel) {
        final double distance = victim.getLocation().distance(attacker.getLocation());

        if (distance < 0.25) {
            super.getDamageHandler().increaseDamage(35.0, event, this.getName());
            return;
        }
        if (distance < 0.5) {
            super.getDamageHandler().increaseDamage(25.0, event, this.getName());
            return;
        }
        if (distance < 0.75) {
            super.getDamageHandler().increaseDamage(15.0, event, this.getName());
            return;
        }
        if (distance < 1.0) {
            super.getDamageHandler().increaseDamage(8.0, event, this.getName());
            return;
        }
        if (distance < 2.0) {
            super.getDamageHandler().increaseDamage(5.0, event, this.getName());
        }
    }

    @Override
    public String getBaseEnchantment() {
        return "assassin";
    }
}
