package net.crankedpvp.crankedenchants.enchantments.legendary;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorIncomingPVPDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class LifeEssence extends ArmorIncomingPVPDamageEventEnchant {

    @ConfigValue
    private double procChance = 0.008;
    @ConfigValue
    private int cooldown = 10;

    public LifeEssence() {
        super("Life Essence", EnchantTier.LEGENDARY, true, 3, GearType.ARMOR, "Chance to regain half a heart when you", "receive damage.");
    }

    @Override
    public void runIncomingDamageEvent(EntityDamageByEntityEvent event, Player victim, LivingEntity attacker, EnchantInfo enchantInfo) {
        if (super.isOnCooldown(victim)) return;

        if (Math.random() < this.procChance * enchantInfo.getLevel()) {
            this.getDamageHandler().healEntity(victim, 1, this.getName());
            super.registerCooldown(victim, cooldown);
        }
    }
}
