package net.crankedpvp.crankedenchants.enchantments.mythic;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorIncomingPVPDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class Dodge extends ArmorIncomingPVPDamageEventEnchant {

    @ConfigValue
    private double procChance = 0.004;
    @ConfigValue
    private double procChanceWhenSneaking = 0.008;

    public Dodge() {
        super("Dodge", EnchantTier.MYTHIC, false, 5, GearType.ARMOR, "Has a chance to dodge physical", "attacks, increased chance when sneaking.");
    }

    @Override
    public void runIncomingDamageEvent(EntityDamageByEntityEvent event, Player victim, LivingEntity attacker, EnchantInfo enchantInfo) {
        double chance = victim.isSneaking() ? procChance * enchantInfo.getLevel() : procChanceWhenSneaking * enchantInfo.getLevel();

        if (Math.random() < chance) {
            super.getDamageHandler().cancelDamage(event, this.getName());
        }
    }
}
