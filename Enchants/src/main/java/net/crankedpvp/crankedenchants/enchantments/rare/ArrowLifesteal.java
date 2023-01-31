package net.crankedpvp.crankedenchants.enchantments.rare;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.enchantstruct.BowEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import org.bukkit.entity.Arrow;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class ArrowLifesteal extends BowEventEnchant {

    @ConfigValue
    private double procChance = 0.2;

    public ArrowLifesteal() {
        super("Arrow Lifesteal", EnchantTier.RARE, 5, GearType.BOW, "Has a chance to steal health from", "your opponent while fighting.");
    }

    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, Player victim, Player attacker, Arrow arrow, EnchantedItemBuilder enchantedItemBuilder) {
        if (Math.random() < this.procChance) {
            super.getDamageHandler().healEntity(attacker, enchantedItemBuilder.getEnchantmentLevel(this), this.getName());
            super.getDamageHandler().removeHealth(victim, enchantedItemBuilder.getEnchantmentLevel(this), this.getName());
        }
    }
}
