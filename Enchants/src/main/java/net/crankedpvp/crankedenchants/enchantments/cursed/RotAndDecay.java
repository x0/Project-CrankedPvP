package net.crankedpvp.crankedenchants.enchantments.cursed;

import net.crankedpvp.crankedenchants.CrankedEnchants;
import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.cache.enchantscache.RotAndDecayCache;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorOutgoingPVPDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedenchants.tasks.RotAndDecayTask;
import net.crankedpvp.crankedenchants.utils.CacheUtils;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import xyz.xenondevs.particle.ParticleBuilder;

public class RotAndDecay extends ArmorOutgoingPVPDamageEventEnchant {

    @ConfigValue
    private int cooldown = 75;
    @ConfigValue
    public double procChance = 0.01;
    @ConfigValue
    private int damageIncrease = 50;

    public RotAndDecay() {
        super("Rot And Decay", EnchantTier.CURSED, false, 10, GearType.LEGGINGS, "Decay the world around you,", "increasingly damage the health and", "durability of enemies standing on the", "decay blocks, dealing massive damage", "on impact.");
    }

    @Override
    public void runOutgoingDamageEvent(EntityDamageByEntityEvent event, Player attacker, LivingEntity victim, EnchantInfo enchantInfo) {
        if (!(victim instanceof Player)) return;
        if (super.isOnCooldown(attacker)) return;

        if (CacheUtils.hasRotAndDecayCache(attacker)) {
            RotAndDecayCache cache = CacheUtils.getRotAndDecayCache(attacker);
            if (cache.isActive()) {
                super.getDamageHandler().increaseDamage(this.damageIncrease, event, this.getName());
                return;
            } else {
                CacheUtils.removeRotAndDecayCache(attacker);
            }
        }

        if (Math.random() < this.procChance * enchantInfo.getLevel()) {
            RotAndDecayTask rotAndDecayTask = new RotAndDecayTask(attacker, 5);
            rotAndDecayTask.runTaskTimer(CrankedEnchants.getInstance(), 0L, 10L);

            RotAndDecayCache cache = CacheUtils.getRotAndDecayCache(attacker);
            cache.updateLastProcTime();
            super.registerCooldown(attacker, this.cooldown);
        }
    }
}
