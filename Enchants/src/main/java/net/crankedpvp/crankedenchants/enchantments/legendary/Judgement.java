package net.crankedpvp.crankedenchants.enchantments.legendary;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorIncomingPVPDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class Judgement extends ArmorIncomingPVPDamageEventEnchant {

    @ConfigValue
    private double procChance = 0.008;
    @ConfigValue
    private int cooldown = 10;

    public Judgement() {
        super("Judgement", EnchantTier.LEGENDARY, true, 5, GearType.ARMOR, "has a chance of adding regeneration to", "yourself when being attacked.");
    }

    @Override
    public void runIncomingDamageEvent(EntityDamageByEntityEvent event, Player victim, LivingEntity attacker, EnchantInfo enchantInfo) {
        if (super.isOnCooldown(victim)) return;

        if (Math.random() < this.procChance * enchantInfo.getLevel()) {
            victim.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, enchantInfo.getAmount() * 20, Math.min(enchantInfo.getAmount() - 1, 1)), true);
            super.registerCooldown(victim, this.cooldown);
        }
    }
}
