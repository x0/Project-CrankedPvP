package net.crankedpvp.crankedenchants.oldenchantments.unique;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorIncomingPVPDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class Molten extends ArmorIncomingPVPDamageEventEnchant {

    @ConfigValue
    private double procChance = 0.06;

    public Molten() {
        super("Molten", EnchantTier.UNIQUE, false, 4, GearType.ARMOR, "Chance of setting your attacker ablaze.");
    }

    @Override
    public void runIncomingDamageEvent(EntityDamageByEntityEvent event, Player victim, LivingEntity attacker, EnchantInfo enchantInfo) {
        if (Math.random() < procChance) {
            attacker.setFireTicks(20 * enchantInfo.getLevel());
        }
    }
}
