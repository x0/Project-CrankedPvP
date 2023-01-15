package net.crankedpvp.crankedenchants.enchantments.rare;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enchantstruct.interfaces.SlownessEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class DeathCurse extends WeaponDamageEventEnchant implements SlownessEnchant {

    @ConfigValue
    private double procChance = 0.006;

    public DeathCurse() {
        super("Death Curse", EnchantTier.RARE, 4, GearType.SWORD, "Chance to proc blindness, wither", "poison and slowness against other", "players.");
    }

    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, LivingEntity victim, Player attacker, int enchantLevel) {
        if (Math.random() < this.procChance * enchantLevel) {
            attacker.addPotionEffect(new PotionEffect(PotionEffectType.WITHER, 80, 0, true));
            attacker.addPotionEffect(new PotionEffect(PotionEffectType.BLINDNESS, 80, 0, true));
            attacker.addPotionEffect(new PotionEffect(PotionEffectType.SLOW, 80, 0, true));
            attacker.addPotionEffect(new PotionEffect(PotionEffectType.POISON, 80, 0, true));
        }
    }
}
