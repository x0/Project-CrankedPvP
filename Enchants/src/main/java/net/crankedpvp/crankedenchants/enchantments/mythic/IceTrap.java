package net.crankedpvp.crankedenchants.enchantments.mythic;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.enchantstruct.BowEventEnchant;
import net.crankedpvp.crankedenchants.struct.enchantstruct.interfaces.SlownessEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import org.bukkit.entity.Arrow;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class IceTrap extends BowEventEnchant implements SlownessEnchant {

    @ConfigValue
    private double procChance = 0.008;

    public IceTrap() {
        super("Ice Trap", EnchantTier.MYTHIC, 4, GearType.BOW, "Chance to slow and snare your enemy", "inside ice when they are hit by your", "arrow.");
    }

    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, Player victim, Player attacker, Arrow arrow, EnchantedItemBuilder enchantedItemBuilder) {
        if (Math.random() < procChance) {
            victim.addPotionEffect(new PotionEffect(PotionEffectType.FAST_DIGGING, enchantedItemBuilder.getEnchantmentLevel(this) * 20, enchantedItemBuilder.getEnchantmentLevel(this) - 1), true);
        }
    }
}
