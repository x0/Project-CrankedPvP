package net.crankedpvp.crankedenchants.enchantments.legendary;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponDeathEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.EnchantType;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDeathEvent;

public class Inquisitive extends WeaponDeathEventEnchant {

    @ConfigValue
    private int expMultiplier = 2;

    public Inquisitive() {
        super("Inquisitive", EnchantTier.LEGENDARY, 4, EnchantType.SWORD, "Increases EXP drops from mobs.");
    }

    @Override
    public void runEntityDeathEvent(EntityDeathEvent event, Player killer, LivingEntity victim, EnchantedItemBuilder enchantedItemBuilder) {
        int level = enchantedItemBuilder.getEnchantmentLevel(this);
        event.setDroppedExp((event.getDroppedExp() * level) * expMultiplier);
    }
}
