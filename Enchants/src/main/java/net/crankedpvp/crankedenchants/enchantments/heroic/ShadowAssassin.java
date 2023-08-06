package net.crankedpvp.crankedenchants.enchantments.heroic;

import net.crankedpvp.crankedenchants.CrankedEnchants;
import net.crankedpvp.crankedenchants.enchantments.ultimate.Assassin;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enchantstruct.interfaces.HeroicEnchantment;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class ShadowAssassin extends WeaponDamageEventEnchant implements HeroicEnchantment {

    private Assassin baseEnchantment;

    public ShadowAssassin() {
        super("Shadow Assassin", EnchantTier.HEROIC, 5, GearType.SWORD, "The closer you are to your enemy,", "the more damage you deal (up to 1.5x).", "However, if you are more than 2 blocks away,", "you will deal LESS damage than normal.");
        Enchantment enchantment = CrankedEnchants.getInstance().getEnchantRegister().getEnchantmentFromID(this.getBaseEnchantment());
        if(enchantment instanceof Assassin) this.baseEnchantment = (Assassin) enchantment;
    }

    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, LivingEntity victim, Player attacker, int level) {
        if(!(victim instanceof Player)) return;
        final double distance = victim.getLocation().distance(attacker.getLocation());

        if (distance < 0.25) {
            super.getDamageHandler().increaseDamage(this.baseEnchantment.getOneQuarterBlocksPerLevel() * level * 2, event, this.getName());
            return;
        }
        if (distance < 0.5) {
            super.getDamageHandler().increaseDamage(this.baseEnchantment.getOneHalfBlocksPerLevel() * level * 2, event, this.getName());
            return;
        }
        if (distance < 0.75) {
            super.getDamageHandler().increaseDamage(this.baseEnchantment.getThreeQuartersBlocksPerLevel() * level * 2, event, this.getName());
            return;
        }
        if (distance < 1.0) {
            super.getDamageHandler().increaseDamage(this.baseEnchantment.getOneBlockPerLevel() * level * 2, event, this.getName());
            return;
        }
        if (distance < 2.0) {
            super.getDamageHandler().increaseDamage(this.baseEnchantment.getTwoBlocksPerLevel() * level * 2, event, this.getName());
        }
    }


    @Override
    public String getBaseEnchantment() {
        return "assassin";
    }

}
