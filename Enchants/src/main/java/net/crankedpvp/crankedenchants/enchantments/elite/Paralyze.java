package net.crankedpvp.crankedenchants.enchantments.elite;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enchantstruct.interfaces.SlownessEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.EnchantType;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class Paralyze extends WeaponDamageEventEnchant implements SlownessEnchant {

    @ConfigValue
    private double procChance = 0.05;

    public Paralyze() {
        super("Paralyze", EnchantTier.ELITE, 4, EnchantType.SWORD, "Gives lightning effect and a chance for slowness and slow swinging.", "Also inflicts direct damage on proc.");
    }

    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, LivingEntity victim, Player attacker, EnchantedItemBuilder enchantedItemBuilder) {
        if (!(victim instanceof Player)) return;
        if (Math.random() < procChance) {
            Player playerVictim = ((Player) victim);
            int level = enchantedItemBuilder.getEnchantmentLevel(this);
            playerVictim.getLocation().getWorld().strikeLightningEffect(playerVictim.getLocation());
            playerVictim.addPotionEffect(new PotionEffect(PotionEffectType.SLOW, 100, level > 2 ? 1 : 0));
            if (level == 4) {
                playerVictim.addPotionEffect(new PotionEffect(PotionEffectType.SLOW_DIGGING, 100, 1));
            }
        }
    }
}
