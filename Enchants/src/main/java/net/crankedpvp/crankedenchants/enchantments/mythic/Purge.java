package net.crankedpvp.crankedenchants.enchantments.mythic;

import net.crankedpvp.crankedarmor.CrankedArmorAPI;
import net.crankedpvp.crankedarmor.struct.ArmorSet;
import net.crankedpvp.crankedenchants.CrankedEnchants;
import net.crankedpvp.crankedenchants.CrankedEnchantsAPI;
import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import org.bukkit.Bukkit;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.potion.PotionEffectType;

public class Purge extends WeaponDamageEventEnchant {


    @ConfigValue
    private double procChance = 0.005;
    @ConfigValue
    private long timeUntilItGivesBackEffectsInTicks = 60;

    public Purge() {
        super("Purge", EnchantTier.MYTHIC, 4, GearType.SWORD, "Has a chance to smite your enemy removing", "their buffs.");
    }

    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, LivingEntity victim, Player attacker, int enchantLevel) {
        if (!(victim instanceof Player)) return;
        if (Math.random() < this.procChance) {
            ArmorSet armorSet = CrankedArmorAPI.getCurrentArmorSet((Player) victim);
            if (armorSet != null) {
                if (armorSet.getID().equals("fortune")) return;
            }
            Player victimPlayer = ((Player) victim);
            victim.getWorld().strikeLightningEffect(victim.getLocation());

            if (CrankedEnchantsAPI.hasEnchantment(victimPlayer, "platemail")) {
                PotionEffectUtils.removePotionEffect(victimPlayer, "PlatemailEnchantRes");

                Bukkit.getScheduler().runTaskLater(CrankedEnchants.getInstance(), () -> {
                    if (CrankedEnchantsAPI.hasEnchantment(victimPlayer, "platemail"))
                        PotionEffectUtils.addPotionEffect(victimPlayer, PotionEffectType.DAMAGE_RESISTANCE, 2, "PlatemailEnchantRes");
                }, this.timeUntilItGivesBackEffectsInTicks);
            }
        }
    }
}
