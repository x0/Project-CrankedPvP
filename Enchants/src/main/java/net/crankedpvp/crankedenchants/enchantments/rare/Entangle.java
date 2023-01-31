package net.crankedpvp.crankedenchants.enchantments.rare;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.enchantstruct.BowEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import org.bukkit.entity.Arrow;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class Entangle extends BowEventEnchant {

    @ConfigValue
    private double procChance = 0.005;

    public Entangle() {
        super("Entangle", EnchantTier.RARE, 4, GearType.BOW, "Chance to immobilize your target when", "they are hit.");
    }

    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, Player victim, Player attacker, Arrow arrow,  EnchantedItemBuilder enchantedItemBuilder) {
        if (Math.random() < this.procChance * enchantedItemBuilder.getEnchantmentLevel(this)) {
            PotionEffectUtils.addPotionEffect(attacker, PotionEffectType.SLOW, 10, this.getID() + "slow", 2);
        }
    }
}
