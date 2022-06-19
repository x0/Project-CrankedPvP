package net.crankedpvp.crankedenchants.enchantments.ultimate;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.EnchantType;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import org.bukkit.Sound;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class Blessed extends WeaponDamageEventEnchant {

    @ConfigValue
    private double procChance = 0.2;
    @ConfigValue
    private String message = "&e&l** BLESSED **";

    public Blessed() {
        super("Blessed", EnchantTier.ULTIMATE, 4, EnchantType.AXE, "Has a chance of removing debuffs.");
    }

    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, LivingEntity victim, Player attacker, EnchantedItemBuilder enchantedItemBuilder) {
        if (Math.random() < (this.procChance * enchantedItemBuilder.getEnchantmentLevel(this))) {
            super.sendMessage(attacker, this.message);
            attacker.playSound(attacker.getLocation(), Sound.SPLASH, 1.2f, 2.0f);
            PotionEffectUtils.bless(attacker);
        }
    }
}
