package net.crankedpvp.crankedenchants.enchantments.cursed;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.cache.enchantscache.CursedMarkCache;
import net.crankedpvp.crankedenchants.struct.cache.enchantscache.SpectralCache;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorIncomingPVPDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enchantstruct.interfaces.Reloadable;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedenchants.utils.CacheUtils;
import net.crankedpvp.crankedutils.utils.PVPUtils;
import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import xyz.xenondevs.particle.ParticleBuilder;
import xyz.xenondevs.particle.ParticleEffect;
import xyz.xenondevs.particle.data.texture.BlockTexture;

public class Spectral extends ArmorIncomingPVPDamageEventEnchant implements Reloadable {

    @ConfigValue
    private double procChance = 0.006;
    @ConfigValue
    private int cooldown = 75;
    private ParticleBuilder particle;
    @ConfigValue
    private int particleAmount = 1000;
    @ConfigValue
    private double particleYoffset = 0.7;
    @ConfigValue
    private double particleSpeed = 0.05;

    public Spectral() {
        super("Spectral", EnchantTier.CURSED, false, 7, GearType.ARMOR, "Chance to gain temporary invisibility", "and invincibility.");
    }

    @Override
    public void runIncomingDamageEvent(EntityDamageByEntityEvent event, Player victim, LivingEntity attacker, EnchantInfo enchantInfo) {
        if (super.isOnCooldown(victim)) return;

        if (Math.random() < this.procChance) {
            super.getDamageHandler().cancelDamage(event, this.getName());

            SpectralCache spectralCache = CacheUtils.getSpectralCache(victim);

            spectralCache.updateLastProcTime();

            victim.playSound(victim.getLocation(), Sound.ENDERMAN_TELEPORT, 1.0F, 0.5F);
            this.particle.setLocation(victim.getLocation().clone().add(0, 0.5, 0)).display(PVPUtils.getNearbyPlayersExceptPlayer(victim, 20));
            victim.addPotionEffect(new PotionEffect(PotionEffectType.INVISIBILITY, 3 * 20, 1, true));
            super.registerCooldown(victim, this.cooldown);
        }
    }

    @EventHandler
    public void onDamageWhileCurseMarkIsActive(EntityDamageByEntityEvent event) {
        if (event.isCancelled()) return;
        if (event.getDamage() <= 0) return;

        if (!(event.getDamager() instanceof Player)) return;
        if (!(event.getEntity() instanceof Player)) return;

        Player victim = (Player) event.getEntity();
        Player attacker = (Player) event.getDamager();

        if (!PVPUtils.canPVP(attacker, victim)) return;

        SpectralCache spectralCache = CacheUtils.getSpectralCache(victim);

        if (!spectralCache.isActive()) return;

        event.setCancelled(true);
    }

    @Override
    public void reloadValues() {
        this.particle = new ParticleBuilder(ParticleEffect.SPELL_WITCH)
                .setAmount(particleAmount)
                .setOffsetY((float) particleYoffset)
                .setSpeed((float) particleSpeed);
    }
}
