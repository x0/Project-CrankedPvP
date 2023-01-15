package net.crankedpvp.crankedenchants.oldenchantments.legendary;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorIncomingPVPDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class Enlighted extends ArmorIncomingPVPDamageEventEnchant {

    @ConfigValue
    public double procChance = 0.075;
    @ConfigValue
    public int cooldown = 20;

    public Enlighted() {
        super("Enlighted", EnchantTier.LEGENDARY, true, 3, GearType.ARMOR, "Has a chance to heal you", "while taking damage");
    }

    @Override
    public void runIncomingDamageEvent(EntityDamageByEntityEvent event, Player victim, LivingEntity attacker, EnchantInfo enchantInfo) {
        if (super.isOnCooldown(victim)) return;

        if (Math.random() < procChance * enchantInfo.getLevel()) {
            super.getDamageHandler().healEntity(victim, enchantInfo.getAmount(), this.getName());
            super.registerCooldown(victim, cooldown);
        }
    }
}
