package net.crankedpvp.crankedenchants.enchantments.rare;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enchantstruct.interfaces.SlownessEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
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
            PotionEffectUtils.addPotionEffect(attacker, PotionEffectType.WITHER, 1, this.getID() + "wither", 3);
            PotionEffectUtils.addPotionEffect(attacker, PotionEffectType.BLINDNESS, 1, this.getID() + "blindness", 3);
            PotionEffectUtils.addPotionEffect(attacker, PotionEffectType.SLOW, 1, this.getID() + "slow", 3);
            PotionEffectUtils.addPotionEffect(attacker, PotionEffectType.POISON, 1, this.getID() + "poison", 3);
        }
    }
}
