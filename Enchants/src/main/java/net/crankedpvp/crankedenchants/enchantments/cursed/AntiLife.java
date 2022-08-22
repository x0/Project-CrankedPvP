package net.crankedpvp.crankedenchants.enchantments.cursed;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorPlayerDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.EnchantType;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageEvent;

public class AntiLife extends ArmorPlayerDamageEventEnchant {
    @ConfigValue
    private double procChance = 0.025;

    public AntiLife() {
        super("Anti Life", EnchantTier.CURSED, false, 10, EnchantType.HELMET, "Wither and poison damage has a chance", "to heal the wearer");
    }

    @Override
    public void runOnDamage(EntityDamageEvent event, Player player, EnchantInfo enchantInfo) {
        if (event.getCause() == EntityDamageEvent.DamageCause.POISON || event.getCause() == EntityDamageEvent.DamageCause.WITHER && Math.random() < procChance*enchantInfo.getLevel()) {
            event.setCancelled(true);
            super.getDamageHandler().healEntity(player, Math.max(1, enchantInfo.getLevel()/2), "Anti Life");
        }
    }
}
