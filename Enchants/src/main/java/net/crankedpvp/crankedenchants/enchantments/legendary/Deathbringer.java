package net.crankedpvp.crankedenchants.enchantments.legendary;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorOutgoingPVPDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.EnchantType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class Deathbringer extends ArmorOutgoingPVPDamageEventEnchant {

    @ConfigValue
    private double procChance = 0.03;
    @ConfigValue
    private double damageBuff = 25;

    public Deathbringer() {
        super("Deathbringer", EnchantTier.LEGENDARY, false, 3, EnchantType.ARMOR, "Has a chance to deal double damage", "to your target.");
    }

    @Override
    public void runOutgoingDamageEvent(EntityDamageByEntityEvent event, Player attacker, LivingEntity victim, EnchantInfo enchantInfo) {
        if (Math.random() < procChance * enchantInfo.getLevel()) {
            super.getDamageHandler().increaseDamage(damageBuff, event, this.getName());
        }
    }
}
