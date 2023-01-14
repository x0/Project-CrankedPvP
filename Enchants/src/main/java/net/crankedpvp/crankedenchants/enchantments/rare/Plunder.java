package net.crankedpvp.crankedenchants.enchantments.rare;

import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponDeathEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDeathEvent;

public class Plunder extends WeaponDeathEventEnchant {

    //TODO: this probs needs to be recoded to work with blazes

    public Plunder() {
        super("Plunder", EnchantTier.RARE, 4, GearType.SWORD, "Chance to receive more loot and EXP", "when killing mobs.");
    }

    @Override
    public void runEntityDeathEvent(EntityDeathEvent event, Player killer, LivingEntity victim, int level) {
        if (victim instanceof Player) return;

        event.setDroppedExp(event.getDroppedExp() * level);
        event.getDrops().forEach(itemStack -> {
            itemStack.setAmount(itemStack.getAmount() + level);
        });
    }
}
