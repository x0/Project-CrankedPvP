package net.crankedpvp.crankedenchants.enchantments.mythic;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.enchantstruct.BowEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import org.bukkit.entity.Arrow;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.potion.PotionEffectType;

public class HolySmite extends BowEventEnchant {

    @ConfigValue
    private double procChance = 0.005;

    public HolySmite() {
        super("Holy Smite", EnchantTier.MYTHIC, 5, GearType.BOW, "Chance to smite your enemy dealing", "damage and removing buffs.");
    }

    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, Player victim, Player attacker, Arrow arrow, EnchantedItemBuilder enchantedItemBuilder) {
        if (Math.random() < procChance) {
            victim.getWorld().strikeLightningEffect(victim.getLocation());
            victim.setHealth(victim.getHealth() - enchantedItemBuilder.getEnchantmentLevel(this));
            victim.removePotionEffect(PotionEffectType.INCREASE_DAMAGE);
        }
    }
}
