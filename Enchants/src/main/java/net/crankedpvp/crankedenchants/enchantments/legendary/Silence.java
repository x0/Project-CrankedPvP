package net.crankedpvp.crankedenchants.enchantments.legendary;

import net.crankedpvp.crankedarmor.CrankedArmorAPI;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedenchants.CrankedEnchants;
import net.crankedpvp.crankedenchants.events.EnchantProcOnEntityEvent;
import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.cache.enchantscache.SilenceCache;
import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enchantstruct.interfaces.Silenceable;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedenchants.utils.CacheUtils;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class Silence extends WeaponDamageEventEnchant {
    @ConfigValue
    private double procChance = 0.05;
    @ConfigValue
    private int cooldown = 30;
    @ConfigValue
    private String messageAttacker = "&5&l* SILENCE &7[{duration}s]&5&l *";
    @ConfigValue
    private String messageVictim = "&5&l* SILENCED &7[{duration}s]&5&l *";

    public Silence() {
        super("Silence", EnchantTier.LEGENDARY, 4, GearType.SWORD, "Chance to stop activation of your enemies enchants.");
    }

    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, LivingEntity victimEntity, Player attacker, int level) {
        if (!(victimEntity instanceof Player)) return;
        if (super.isOnCooldown(attacker)) return;


        Player victimPlayer = (Player) victimEntity;

        if (Math.random() < this.procChance * level) {

            SilenceCache silenceCache = CacheUtils.getSilenceCache(victimPlayer);
            if (silenceCache.isSilenced()) return;
            ArmorSet armorSet = CrankedArmorAPI.getCurrentArmorSet(victimPlayer);
            if (armorSet != null) {
                if (armorSet.getID().equals("diablo")) return;
            }

            silenceCache.setSilenced(true);

            Bukkit.getScheduler().runTaskLater(CrankedEnchants.getInstance(), () -> silenceCache.setSilenced(false), level * 20L);
            super.registerCooldown(attacker, this.cooldown);
            super.sendMessage(attacker, this.messageAttacker, str -> str.replace("{duration}", String.valueOf(level + 3)));
            super.sendMessage(victimEntity, this.messageVictim, str -> str.replace("{duration}", String.valueOf(level + 3)));
            victimEntity.getWorld().playSound(victimEntity.getLocation(), Sound.WITHER_HURT, 1.0f, 0.25f);
        }
    }

    @EventHandler
    public void runEnchantDamageProcEvent(EnchantProcOnEntityEvent event) {
        if (!(event.getEnchantment() instanceof Silenceable)) return;
        if (!(event.getVictim() instanceof Player)) return;

        if (CacheUtils.getSilenceCache((Player) event.getVictim()).isSilenced()) event.setCancelled(true);
    }
}
