package net.crankedpvp.crankedenchants.enchantments.cursed;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.potion.PotionEffectType;

public class Enrage extends WeaponDamageEventEnchant {

    @ConfigValue
    public double procChance = 0.01;

    public Enrage() {
        super("Enrage", EnchantTier.CURSED, 5, GearType.AXE, "Chance to give you a strength buff on", "attack which lasts a couple of", "seconds.");
    }

    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, LivingEntity victim, Player attacker, int level) {
        if (!(victim instanceof Player)) return;

        if (Math.random() < this.procChance * level) {
            PotionEffectUtils.addPotionEffect(attacker, PotionEffectType.INCREASE_DAMAGE,2, this.getName(), 4);
        }
    }
}
