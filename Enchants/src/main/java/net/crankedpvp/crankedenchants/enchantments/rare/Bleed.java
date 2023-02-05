package net.crankedpvp.crankedenchants.enchantments.rare;

import com.massivecraft.factions.FPlayer;
import com.massivecraft.factions.FPlayers;
import com.massivecraft.factions.perms.Relation;
import net.crankedpvp.crankedenchants.CrankedEnchants;
import net.crankedpvp.crankedenchants.CrankedEnchantsAPI;
import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.cache.enchantscache.BleedStacksCache;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedenchants.utils.CacheUtils;
import net.crankedpvp.crankedmasks.CrankedMasksAPI;
import net.crankedpvp.crankedutils.utils.PVPUtils;
import org.bukkit.Effect;
import org.bukkit.GameMode;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class Bleed extends WeaponDamageEventEnchant {

    @ConfigValue
    private double procChance = 0.03;

    public Bleed() {
        super("Bleed", EnchantTier.RARE, 6, GearType.AXE, "Applies bleed stacks to enemies that", "decrease their movement speed.");
    }

    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, LivingEntity victim, Player attacker, int level) {
        if (!(victim instanceof Player)) return;
        Player victimPlayer = (Player) victim;
        if(CrankedMasksAPI.hasMaskEquipped(victimPlayer, "bandage")) return;

        int deepWoundsLevel = CrankedEnchantsAPI.hasEnchantment(attacker, "deepwounds") ? CrankedEnchantsAPI.getEnchantmentLevel(attacker, "deepwounds") : 0;
        if (Math.random() < (this.procChance * (level + deepWoundsLevel))) {
            BleedStacksCache victimBleedStack = CacheUtils.getBleedStackCache(victimPlayer);

            if (victimBleedStack.getLastBleedStackTime() + 30000 < System.currentTimeMillis()) {
                victimBleedStack.updateLastBleedStackTime();
                victimBleedStack.resetBleedStack();
                return;
            }

            victim.addPotionEffect(
                    new PotionEffect(PotionEffectType.SLOW,
                            (victimBleedStack.getBleedStack() + 1) * 20,
                            Math.min(victimBleedStack.getBleedStack() - 1, 1)),
                    true
            );

            victim.getWorld().playEffect(victim.getEyeLocation(), Effect.STEP_SOUND, Material.REDSTONE_BLOCK);
            victimBleedStack.incrementBleedStack();
            victimBleedStack.updateLastBleedStackTime();

            FPlayer fPlayer = FPlayers.getInstance().getByPlayer(victimPlayer);
            for (Entity entity : victim.getNearbyEntities(7, 7, 7)) {
                if (!(entity instanceof Player)) continue;
                Player nearbyPlayer = (Player) entity;
                if (nearbyPlayer.getGameMode() != GameMode.SURVIVAL) continue;
                if (!PVPUtils.canPvPInRegion(nearbyPlayer)) continue;
                FPlayer fPlayerNearby = FPlayers.getInstance().getByPlayer(nearbyPlayer);
                if (fPlayer.getRelationTo(fPlayerNearby).isAtLeast(Relation.TRUCE)) continue;
                Enchantment enchantment = CrankedEnchants.getInstance().getEnchantRegister().getEnchantmentFromID("bloodlust");
                if (CrankedEnchantsAPI.hasEnchantment(nearbyPlayer, enchantment))
                    super.getDamageHandler().healEntity(nearbyPlayer, 2, "Blood Lust");
            }
        }
    }
}
