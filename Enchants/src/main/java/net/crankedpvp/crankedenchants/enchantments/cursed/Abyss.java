package net.crankedpvp.crankedenchants.enchantments.cursed;

import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.cache.enchantscache.AbyssCache;
import net.crankedpvp.crankedenchants.struct.cache.enchantscache.NaturesWrathCache;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorIncomingPVPDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.EnchantType;
import net.crankedpvp.crankedenchants.utils.CacheUtils;
import net.crankedpvp.crankedutils.utils.PVPUtils;
import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerKickEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.potion.PotionEffectType;

public class Abyss extends ArmorIncomingPVPDamageEventEnchant {

    @ConfigValue
    private double procChance = 0.075;
    @ConfigValue
    private int durationInSeconds = 3;
    public Abyss() {
        super("Abyss", EnchantTier.CURSED, false, 4, EnchantType.BOOTS, "When at low health, you have a chance", "to freeze enemies in a 6 block radius", "for a short amount of time.");
    }

    @Override
    public void runIncomingDamageEvent(EntityDamageByEntityEvent event, Player victim, LivingEntity attacker, EnchantInfo enchantInfo) {
        if (super.isOnCooldown(victim)) return;

        if (Math.random() < procChance * enchantInfo.getLevel() && victim.getHealth() < enchantInfo.getLevel()*2) {
            for (Player enemy : PVPUtils.getNearbyEnemyPlayersExceptPlayer(victim, 6)) {
                AbyssCache abyssCache = CacheUtils.getAbyssCache(enemy);
                abyssCache.applyAbyssEffect(enemy, enchantInfo.getLevel());

            }
            super.registerCooldown(victim, 30);
        }
    }

    @EventHandler
    public void onPlayerLeaveWhileAbyss(PlayerQuitEvent event) {
        AbyssCache abyssCache = CacheUtils.getAbyssCache(event.getPlayer());
        if (abyssCache.isAffected()) {
            abyssCache.removeAbyssEffect(event.getPlayer());
        }
    }

    @EventHandler
    public void onPlayerLeaveWhileAbyss(PlayerKickEvent event) {
        AbyssCache abyssCache = CacheUtils.getAbyssCache(event.getPlayer());
        if (abyssCache.isAffected()) {
            abyssCache.removeAbyssEffect(event.getPlayer());
        }
    }

    @EventHandler
    public void onPlayerDeathWhileAbyss(PlayerDeathEvent event) {
        AbyssCache abyssCache = CacheUtils.getAbyssCache(event.getEntity());
        if (abyssCache.isAffected()) {
            abyssCache.removeAbyssEffect(event.getEntity());
        }
    }
}
