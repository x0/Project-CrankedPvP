package net.crankedpvp.crankedenchants.oldenchantments.heroic;

import com.massivecraft.factions.FPlayer;
import com.massivecraft.factions.FPlayers;
import com.massivecraft.factions.perms.Relation;
import net.crankedpvp.crankedenchants.CrankedEnchants;
import net.crankedpvp.crankedenchants.CrankedEnchantsAPI;
import net.crankedpvp.crankedenchants.oldenchantments.ultimate.Bleed;
import net.crankedpvp.crankedenchants.struct.cache.enchantscache.BleedStacksCache;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedenchants.struct.enchantstruct.WeaponDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enchantstruct.interfaces.HeroicEnchantment;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedenchants.utils.CacheUtils;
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

public class DeepBleed extends WeaponDamageEventEnchant implements HeroicEnchantment {

    private Bleed baseEnchantment;

    public DeepBleed() {
        super("Deep Bleed", EnchantTier.HEROIC, 6, GearType.AXE, "Applies bleed stacks to enemies that", "decrease their movement speed.");
        Enchantment enchantment = CrankedEnchants.getInstance().getEnchantRegister().getEnchantmentFromID(this.getBaseEnchantment());
        if(enchantment instanceof Bleed) this.baseEnchantment = (Bleed) enchantment;

    }

    @Override
    public void runEntityDamageByEntityEvent(EntityDamageByEntityEvent event, LivingEntity victim, Player attacker, int level) {
        if(!(victim instanceof Player)) return;
        int deepWoundsLevel = CrankedEnchantsAPI.hasEnchantment(attacker, "deepwounds") ? CrankedEnchantsAPI.getEnchantmentLevel(attacker, "deepwounds") : 0;
        if(Math.random() < (this.baseEnchantment.procChance * ((this.baseEnchantment.getMax() + level) + deepWoundsLevel))) {
            Player victimPlayer = (Player) victim;
            BleedStacksCache victimBleedStack = CacheUtils.getBleedStackCache(victimPlayer);

            if(victimBleedStack.getLastBleedStackTime() + 30000 < System.currentTimeMillis()) {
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
            for(Entity entity : victim.getNearbyEntities(7, 7, 7)) {
                if(!(entity instanceof Player)) continue;
                Player nearbyPlayer = (Player) entity;
                if(nearbyPlayer.getGameMode() != GameMode.SURVIVAL) continue;
                if(!PVPUtils.canPvPInRegion(nearbyPlayer)) continue;
                FPlayer fPlayerNearby = FPlayers.getInstance().getByPlayer(nearbyPlayer);
                if(fPlayer.getRelationTo(fPlayerNearby).isAtLeast(Relation.TRUCE)) continue;
                Enchantment enchantment = CrankedEnchants.getInstance().getEnchantRegister().getEnchantmentFromID("bloodlust");
                if(CrankedEnchantsAPI.hasEnchantment(nearbyPlayer, enchantment))
                    super.getDamageHandler().healEntity(nearbyPlayer, 2, "Blood Lust");
            }
        }
    }

    @Override
    public String getBaseEnchantment() {
        return "bleed";
    }
}
