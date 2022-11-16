package net.crankedpvp.crankedenchants.enchantments.ultimate;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorIncomingPVPDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enchantstruct.interfaces.Reloadable;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedutils.utils.PVPUtils;
import org.bukkit.Sound;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import xyz.xenondevs.particle.ParticleBuilder;
import xyz.xenondevs.particle.ParticleEffect;

public class Dodge extends ArmorIncomingPVPDamageEventEnchant implements Reloadable {

    @ConfigValue
    private double procChance = 0.0008;
    @ConfigValue
    private double procChanceWhenSneaking = 0.002;
    @ConfigValue
    private long cooldown = 5;
    @ConfigValue
    private String message = "&e*DODGED*";

    private ParticleBuilder particle;

    @ConfigValue
    private int particleAmount = 50;
    @ConfigValue
    private double particleYoffset = 1.0;
    @ConfigValue
    private double particleSpeed = 0.1;

    public Dodge() {
        super("Dodge", EnchantTier.ULTIMATE, false, 5, GearType.ARMOR, "Has a chance to dodge physical", "attacks, increased chance when sneaking.");
        this.reloadValues();
    }

    @Override
    public void runIncomingDamageEvent(EntityDamageByEntityEvent event, Player victim, LivingEntity attacker, EnchantInfo enchantInfo) {
        if (this.isOnCooldown(victim)) return;

        double chance = victim.isSneaking() ? this.procChanceWhenSneaking * enchantInfo.getLevel() : this.procChance * enchantInfo.getLevel();

        if (Math.random() < chance) {
            super.getDamageHandler().cancelDamage(event, this.getName());
            super.sendMessage(victim, this.message);
            victim.getWorld().playSound(victim.getLocation(), Sound.BAT_TAKEOFF, 1.0f, 0.75f);
            this.particle.setLocation(victim.getLocation()).display(PVPUtils.getNearbyPlayersExceptPlayer(victim, 30));
            super.registerCooldown(victim, this.cooldown);
        }
    }

    @Override
    public void reloadValues() {
        this.particle = new ParticleBuilder(ParticleEffect.CLOUD)
                .setAmount(this.particleAmount)
                .setOffsetY((float) this.particleYoffset)
                .setSpeed((float) this.particleSpeed);
    }
}
