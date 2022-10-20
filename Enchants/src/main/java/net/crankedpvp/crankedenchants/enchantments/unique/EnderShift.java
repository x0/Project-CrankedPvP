package net.crankedpvp.crankedenchants.enchantments.unique;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorIncomingPVPDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enchantstruct.interfaces.Reloadable;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.EnchantType;
import net.crankedpvp.crankedutils.utils.PVPUtils;
import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import org.bukkit.Effect;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.potion.PotionEffectType;
import xyz.xenondevs.particle.ParticleBuilder;
import xyz.xenondevs.particle.ParticleEffect;

public class EnderShift extends ArmorIncomingPVPDamageEventEnchant implements Reloadable {

    @ConfigValue
    private double procChance = 0.4;
    @ConfigValue
    private int cooldown = 70;
    @ConfigValue
    private String message = "&d&l(!) &dYou were about to die so you entered the Ender dimension, escape to safety!";

    private ParticleBuilder particle;

    @ConfigValue
    private int particleAmount = 50;
    @ConfigValue
    private double particleYoffset = 1.0;
    @ConfigValue
    private double particleSpeed = 0.1;

    public EnderShift() {
        super("Ender Shift", EnchantTier.UNIQUE, false, 3, EnchantType.BOOTS_AND_HELMET, "&fGives speed and health boost when on low health", "&ffor a temporary amount of time.");
        this.reloadValues();
    }

    @Override
    public void runIncomingDamageEvent(EntityDamageByEntityEvent event, Player victim, LivingEntity attacker, EnchantInfo enchantInfo) {
        if (victim.getHealth() - event.getFinalDamage() > 3) return;
        if (super.isOnCooldown(victim)) return;

        if (Math.random() < procChance) {
            super.getDamageHandler().cancelDamage(event, this.getName());
            victim.playSound(victim.getLocation(), Sound.ENDERDRAGON_GROWL, 1.0F, 0.5F);
            PotionEffectUtils.addPotionEffect(victim, PotionEffectType.SPEED,  enchantInfo.getLevel() + 1, "endershift_speed", (enchantInfo.getLevel() + 1) * 20);
            PotionEffectUtils.addPotionEffect(victim, PotionEffectType.ABSORPTION,  enchantInfo.getLevel() + 2, "endershift_absorption", enchantInfo.getLevel() * 20);
            //victim.addPotionEffect(new PotionEffect(PotionEffectType.ABSORPTION, enchantInfo.getLevel() * 20, enchantInfo.getLevel() + 2, true));
            //victim.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, (enchantInfo.getLevel() + 1) * 20, enchantInfo.getLevel() + 1, true));
            super.registerCooldown(victim, cooldown);
            this.particle.setLocation(victim.getLocation()).display(PVPUtils.getNearbyPlayersExceptPlayer(victim, 30));
            victim.playEffect(victim.getLocation(), Effect.STEP_SOUND, Material.ICE);
        }
    }

    @Override
    public void reloadValues() {
        this.particle = new ParticleBuilder(ParticleEffect.SPELL_WITCH)
                .setAmount(particleAmount)
                .setOffsetY((float) particleYoffset)
                .setSpeed((float) particleSpeed);
    }
}
