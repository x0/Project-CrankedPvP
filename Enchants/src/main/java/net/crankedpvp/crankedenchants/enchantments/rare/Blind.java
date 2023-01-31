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

public class Blind extends BowEventEnchant {

    @ConfigValue
    private double procChance = 0.03;

    public Blind() {
        super("Blind", EnchantTier.RARE, 3, GearType.BOW, "Chance of causing blindness", "when attacking.");
    }

    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, Player victim, Player attacker, Arrow arrow, EnchantedItemBuilder enchantedItemBuilder) {
        if (victim.hasPotionEffect(PotionEffectType.BLINDNESS)) return;
        if (Math.random() < this.procChance * enchantedItemBuilder.getEnchantmentLevel(this))
            PotionEffectUtils.addPotionEffect(attacker, PotionEffectType.BLINDNESS, 1, this.getID() + "blindness", enchantedItemBuilder.getEnchantmentLevel(this));

    }
}
