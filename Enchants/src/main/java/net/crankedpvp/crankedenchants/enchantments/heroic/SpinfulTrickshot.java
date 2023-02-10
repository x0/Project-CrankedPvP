package net.crankedpvp.crankedenchants.enchantments.heroic;

import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enchantstruct.interfaces.HeroicEnchantment;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class SpinfulTrickshot extends WeaponDamageEventEnchant implements HeroicEnchantment {

    public SpinfulTrickshot() {
        super("Spinful Trickshot", EnchantTier.HEROIC, 5, GearType.SWORD, "Chance to deal a delayed hit and spin", "your opponent around, Requires", "Trickshot V enchant on item to apply.");
    }

    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, LivingEntity victim, Player attacker, int enchantLevel) {

    }

    @Override
    public String getBaseEnchantment() {
        return "trickshot";
    }
}
