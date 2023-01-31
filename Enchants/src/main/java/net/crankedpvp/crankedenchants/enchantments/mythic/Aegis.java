package net.crankedpvp.crankedenchants.enchantments.mythic;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorIncomingPVPDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class Aegis extends ArmorIncomingPVPDamageEventEnchant {

    @ConfigValue
    private double procChance = 0.01;
    @ConfigValue
    private double healAmount = 1.5;

    public Aegis() {
        super("Aegis", EnchantTier.MYTHIC, false, 5, GearType.CHESTPLATE, "Chance to regain health when blocking", "with a sword");
    }

    @Override
    public void runIncomingDamageEvent(EntityDamageByEntityEvent event, Player victim, LivingEntity attacker, EnchantInfo enchantInfo) {
        if (!victim.isBlocking()) return;
        if (Math.random() < this.procChance * enchantInfo.getLevel()) {
            super.getDamageHandler().healEntity(victim, this.healAmount, this.getID());
        }
    }
}
