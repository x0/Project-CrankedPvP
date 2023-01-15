package net.crankedpvp.crankedenchants.oldenchantments.elite;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorIncomingPVPDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class Stormcaller extends ArmorIncomingPVPDamageEventEnchant {

    @ConfigValue
    private double procChance = 0.01;

    public Stormcaller() {
        super("Stormcaller", EnchantTier.ELITE, false, 4, GearType.ARMOR, "Strikes lightning on attacking players. ");
    }

    @Override
    public void runIncomingDamageEvent(EntityDamageByEntityEvent event, Player victim, LivingEntity attacker, EnchantInfo enchantInfo) {
        if (Math.random() < procChance * enchantInfo.getLevel()) {
            attacker.getLocation().getWorld().strikeLightningEffect(attacker.getLocation());
        }
    }
}
