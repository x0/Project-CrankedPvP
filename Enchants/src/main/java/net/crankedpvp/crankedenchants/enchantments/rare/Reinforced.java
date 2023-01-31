package net.crankedpvp.crankedenchants.enchantments.rare;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorIncomingPVPDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import org.bukkit.Sound;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class Reinforced extends ArmorIncomingPVPDamageEventEnchant {

    @ConfigValue
    private double procChance = 0.01;
    @ConfigValue
    private int durationInSeconds = 2;
    @ConfigValue
    private int potionEffectLevel = 3;

    public Reinforced() {
        super("Reinforced", EnchantTier.RARE, true, 5, GearType.ARMOR, "When at low HP, you will receive a", "damage resistance buff.");
    }

    @Override
    public void runIncomingDamageEvent(EntityDamageByEntityEvent event, Player victim, LivingEntity attacker, EnchantInfo enchantInfo) {
        if (victim.getHealth() - event.getFinalDamage() > 10) return;
        if (super.isOnCooldown(victim)) return;

        if (Math.random() < this.procChance * enchantInfo.getLevel()) { // level can go up to 20 because the enchant is stackable & max lvl is 5 so 4 x 5 = 20

            PotionEffectUtils.addPotionEffect(victim, PotionEffectType.DAMAGE_RESISTANCE, this.potionEffectLevel, this.getID(), this.durationInSeconds);

            super.registerCooldown(victim, 70);
        }
    }
}
