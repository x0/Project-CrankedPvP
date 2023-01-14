package net.crankedpvp.crankedenchants.oldenchantments.legendary;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorIncomingPVPDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.potion.PotionEffectType;

public class Judgement extends ArmorIncomingPVPDamageEventEnchant {

    @ConfigValue
    private double procChance = 0.01;
    @ConfigValue
    private int durationInSeconds = 2;
    public Judgement() {
        super("Judgement", EnchantTier.LEGENDARY, false, 5, GearType.ARMOR, "Chance of adding regeneration to", "yourself when being attacked");
    }

    @Override
    public void runIncomingDamageEvent(EntityDamageByEntityEvent event, Player victim, LivingEntity attacker, EnchantInfo enchantInfo) {
        if (super.isOnCooldown(victim)) return;

        int level = enchantInfo.getLevel() <= 3 ? 0 : enchantInfo.getLevel() - 3;
        if (Math.random() < procChance * enchantInfo.getLevel()) {
            PotionEffectUtils.addPotionEffect(victim, PotionEffectType.REGENERATION, level, "JudgementEnchant", durationInSeconds);
            super.registerCooldown(victim, 30);
        }
    }
}
