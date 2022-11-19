package net.crankedpvp.crankedenchants.enchantments.heroic;

import net.crankedpvp.crankedenchants.CrankedEnchants;
import net.crankedpvp.crankedenchants.CrankedEnchantsAPI;
import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorIncomingPVPDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedenchants.struct.enchantstruct.interfaces.HeroicEnchantment;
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

public class EtherealDodge extends ArmorIncomingPVPDamageEventEnchant implements Reloadable, HeroicEnchantment {

    @ConfigValue
    private double procChance = 0.0009;
    @ConfigValue
    private double procChanceWhenSneaking = 0.0023;
    @ConfigValue
    private long cooldown = 5;
    @ConfigValue
    private String message = "&6*ETHEREAL DODGED*";

    private ParticleBuilder particle;

    @ConfigValue
    private int particleAmount = 50;
    @ConfigValue
    private double particleYoffset = 1.0;
    @ConfigValue
    private double particleSpeed = 0.1;

    private Enchantment baseEnchantment;

    public EtherealDodge() {
        super("Dodge", EnchantTier.ULTIMATE, false, 1, GearType.ARMOR, "Has a chance to dodge physical", "attacks, increased chance when sneaking.");
        this.reloadValues();
        this.baseEnchantment = CrankedEnchants.getInstance().getEnchantRegister().getEnchantmentFromID(this.getBaseEnchantment();
    }

    @Override
    public void runIncomingDamageEvent(EntityDamageByEntityEvent event, Player victim, LivingEntity attacker, EnchantInfo enchantInfo) {
        if (this.isOnCooldown(victim)) return;

        double chance = victim.isSneaking() ? this.procChanceWhenSneaking * (baseEnchantment.getMax()) + 5 : this.procChance * (baseEnchantment.getMax() + 5);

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

    @Override
    public String getBaseEnchantment() {
        return "dodge";
    }
}
