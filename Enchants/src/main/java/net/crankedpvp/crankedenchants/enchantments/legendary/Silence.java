package net.crankedpvp.crankedenchants.enchantments.legendary;

import net.crankedpvp.adminweapons.AdminWeaponsAPI;
import net.crankedpvp.crankedarmor.CrankedArmorAPI;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedenchants.CrankedEnchants;
import net.crankedpvp.crankedenchants.CrankedEnchantsAPI;
import net.crankedpvp.crankedenchants.events.EnchantProcOnEntityEvent;
import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.cache.cooldowns.DragonReflectSilenceCooldown;
import net.crankedpvp.crankedenchants.struct.cache.enchantscache.SilenceCache;
import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enchantstruct.interfaces.Silenceable;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedenchants.utils.CacheUtils;
import net.crankedpvp.crankedmasks.CrankedMasksAPI;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.CooldownUtils;
import net.crankedpvp.staritems.StarItemsAPI;
import net.crankedpvp.staritems.StarItemsPlugin;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

import java.util.concurrent.ThreadLocalRandom;

public class Silence extends WeaponDamageEventEnchant {

    @ConfigValue
    private double procChance = 0.05;
    @ConfigValue
    private int cooldown = 30;
    @ConfigValue
    private String messageAttacker = "&5&l* SILENCE &7[{duration}s]&5&l *";
    @ConfigValue
    private String messageVictim = "&5&l* SILENCED &7[{duration}s]&5&l *";

    @ConfigValue
    private int dragonSetReflectSilenceCooldown = 15;

    @ConfigValue
    private int dragonSetReflectSilenceChance = 20;

    @ConfigValue
    private String dragonSetReflectSilenceMessage = "&d&lDragon &8➥ &7You have reflected your opponents &6silence &7enchant";

    public Silence() {
        super("Silence", EnchantTier.LEGENDARY, 4, GearType.SWORD, "Chance to stop activation of your enemies enchants.");
    }

    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, LivingEntity victimEntity, Player attacker, int level) {
        if (!(victimEntity instanceof Player)) return;
        if (super.isOnCooldown(attacker)) return;


        Player victimPlayer = (Player) victimEntity;

        double extraProcChance = 0;
        if(AdminWeaponsAPI.hasAdminWeaponEquipped(attacker, "yorukazu")) {
            extraProcChance+=15;
        }
        if (Math.random() < (this.procChance * level) * (1+(extraProcChance/100))) {


            SilenceCache silenceCache = CacheUtils.getSilenceCache(victimPlayer);
            if (silenceCache.isSilenced()) return;


            ArmorSet armorSet = CrankedArmorAPI.getCurrentArmorSet(victimPlayer);
            if(armorSet!= null && armorSet.getID().equals("dragon") && ThreadLocalRandom.current().nextInt(101) < (this.dragonSetReflectSilenceChance)) {
                if(!CooldownUtils.isCooldownActive(victimPlayer, "dragonreflectsilence")) {
                    CooldownUtils.registerCooldown(victimPlayer, new DragonReflectSilenceCooldown("dragonreflectsilence", this.dragonSetReflectSilenceCooldown));
                    this.runEntityDamageByEntityEvent(event, attacker, victimPlayer, level);
                    victimPlayer.sendMessage(CC.translate(this.dragonSetReflectSilenceMessage));
                }
            }

            if(CrankedMasksAPI.hasMaskEquipped(victimPlayer, "antisilence") && Math.random() <= 0.1) {
                victimPlayer.sendMessage(CC.translate("&f&l* ANTI SILENCE &7[BLOCKED SILENCE]&f&l *"));
                return;
            }
            silenceCache.setSilenced(true);
            int silenceTime = level;

            if (CrankedEnchantsAPI.hasWeaponEnchantment(attacker, "solitude")) {
                silenceTime += CrankedEnchantsAPI.getWeaponEnchantmentLevel(attacker, "solitude");
            }


            if(StarItemsAPI.playerHasStarItemInCache(victimPlayer)) {
                if (StarItemsAPI.getStarItemFromCache(attacker).contains(StarItemsPlugin.getInstance().getStarItemManager().getStarItemFromID("blackoutblindfold"))) {
                    silenceTime*=1.35;
                }
                if (StarItemsAPI.getStarItemFromCache(victimPlayer).contains(StarItemsPlugin.getInstance().getStarItemManager().getStarItemFromID("absence"))) {
                    silenceTime*=0.75;
                }
            }


            if(AdminWeaponsAPI.hasAdminWeaponEquipped(attacker, "kazeshini")) {
                silenceTime*=1.125;
            }
            if(AdminWeaponsAPI.hasAdminWeaponEquipped(attacker, "yorukazu")) {
                silenceTime*=1.25;
            }


            if(CrankedMasksAPI.hasMaskEquipped(victimPlayer, "antisilence")) {
                silenceTime*=0.85;
            }

            Bukkit.getScheduler().runTaskLater(CrankedEnchants.getInstance(), () -> silenceCache.setSilenced(false), silenceTime * 20L);
            super.registerCooldown(attacker, this.cooldown);
            int finalSilenceTime = silenceTime;
            super.sendMessage(attacker, this.messageAttacker, str -> str.replace("{duration}", String.valueOf(finalSilenceTime)));
            super.sendMessage(victimEntity, this.messageVictim, str -> str.replace("{duration}", String.valueOf(finalSilenceTime)));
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
