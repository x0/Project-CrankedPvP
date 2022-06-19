package net.crankedpvp.crankedenchants.enchantments.simple;

import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponDeathEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.EnchantType;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import net.crankedpvp.crankedutils.utils.items.SkullUtils;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDeathEvent;

public class Decapitation extends WeaponDeathEventEnchant {

    public Decapitation() {
        super("Decapitation", EnchantTier.SIMPLE, 3, EnchantType.AXE, "Victims have a chance of dropping their head on death.");
    }

    @Override
    public void runEntityDeathEvent(EntityDeathEvent event, Player killer, LivingEntity victim, EnchantedItemBuilder enchantedItemBuilder) {
        if (!(victim instanceof Player)) return;
        killer.getInventory().addItem(SkullUtils.getSkullFromPlayer(((Player) victim)));
    }
}
