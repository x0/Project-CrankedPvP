package net.crankedpvp.crankedenchants.enchantments.unique;

import com.massivecraft.factions.FPlayer;
import com.massivecraft.factions.FPlayers;
import com.massivecraft.factions.perms.Relation;
import net.crankedpvp.crankedenchants.CrankedEnchants;
import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorIncomingPVPDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.EnchantType;
import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.entity.*;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.potion.PotionEffectType;

import java.util.ArrayList;

public class PlagueCarrier extends ArmorIncomingPVPDamageEventEnchant {

    public PlagueCarrier() {
        super("Plague Carrier", EnchantTier.UNIQUE, false, 8, EnchantType.LEGGINGS, "When near death summons creepers and debuffs to avenge you.");
    }

    @Override
    public void runIncomingDamageEvent(EntityDamageByEntityEvent event, Player victim, LivingEntity attacker, EnchantInfo enchantInfo) {
        double dmg = event.getFinalDamage();
        if (victim.getHealth() - dmg <= 0.0) {
            int radius = Math.round((float) enchantInfo.getLevel() * 1.5f);
            ArrayList<LivingEntity> victims = new ArrayList<LivingEntity>();
            FPlayer fp = FPlayers.getInstance().getByPlayer(victim);
            for (Entity ent : victim.getNearbyEntities((double) radius, (double) radius, (double) radius)) {
                if (!(ent instanceof LivingEntity) || ent instanceof Player && FPlayers.getInstance().getByPlayer((Player) ent).getRelationTo(fp).isAtLeast(Relation.TRUCE))
                    continue;
                victims.add((LivingEntity) ent);
            }

            victim.getWorld().playSound(victim.getLocation(), Sound.CREEPER_HISS, 2.0f, 0.75f);
            for (LivingEntity livingEntity : victims) {
                if (!(livingEntity instanceof Player)) continue;
                livingEntity.getWorld().playSound(livingEntity.getLocation(), Sound.CREEPER_HISS, 1.6f, 0.75f);
                PotionEffectUtils.addPotionEffect((Player) livingEntity, PotionEffectType.POISON, enchantInfo.getLevel() >= 7 ? 1 : 0, "plague_carrier_poison_death", (2 + enchantInfo.getLevel()) * 20);
                //livingEntity.addPotionEffect(new PotionEffect(PotionEffectType.POISON, (2 + enchantInfo.getLevel()) * 20, enchantInfo.getLevel() >= 7 ? 1 : 0));
            }
            for (int plagueCarriers = radius / 2; plagueCarriers > 0; --plagueCarriers) {
                this.spawnPlagueCreeper(victim.getLocation().add(0.0, 1.0, 0.0), enchantInfo.getLevel());
            }

        }
    }

    @EventHandler
    public void onEntityExplode(EntityExplodeEvent event) {
        if (event.getEntity() != null && event.getEntity().hasMetadata("plagueCarrier")) {
            event.setYield(0.0f);
            int level = event.getEntity().getMetadata("plagueCarrier").get(0).asInt();
            Location loc = event.getLocation();
            loc.getWorld().playSound(loc, Sound.EXPLODE, 1.0f, 1.0f);

            for (Entity ent : event.getEntity().getNearbyEntities(5.0, 4.0, 5.0)) {
                if (!(ent instanceof LivingEntity)) continue;
                LivingEntity le = (LivingEntity)ent;
                if(!(le instanceof Player))continue;
                Player nearbyPlayer = (Player)le;
                PotionEffectUtils.addPotionEffect(nearbyPlayer, PotionEffectType.POISON, level == 8 ? 2 : (level >= 4 ? 1 : 0), "plague_carrier_poison", level * 2 * 20);
                //le.addPotionEffect(new PotionEffect(PotionEffectType.POISON, level * 2 * 20, level == 8 ? 2 : (level >= 4 ? 1 : 0)));
                if (level >= 3) {
                    PotionEffectUtils.addPotionEffect(nearbyPlayer, PotionEffectType.BLINDNESS, level == 8 ? 2 : (level >= 4 ? 1 : 0), "plague_carrier_blindness", level * 2 * 20);
                    //le.addPotionEffect(new PotionEffect(PotionEffectType.BLINDNESS, level * 2 * 20, level == 8 ? 2 : (level >= 4 ? 1 : 0)));
                }
                if (level >= 6) {
                    PotionEffectUtils.addPotionEffect(nearbyPlayer, PotionEffectType.WEAKNESS, level == 8 ? 2 : 1, "plague_carrier_weakness", level * 2 * 20);
                    //le.addPotionEffect(new PotionEffect(PotionEffectType.WEAKNESS, level * 2 * 20, level == 8 ? 2 : 1));
                }
                if (level != 8) continue;
                PotionEffectUtils.addPotionEffect(nearbyPlayer, PotionEffectType.SLOW, 2, "plague_carrier_slow", level * 2 * 20);
                //le.addPotionEffect(new PotionEffect(PotionEffectType.SLOW, level * 2 * 20, 2));
            }
            event.getEntity().remove();
        }
    }

    @EventHandler
    public void onEntityDeath(EntityDeathEvent e) {
        if (e.getEntity().hasMetadata("plagueCarrier")) {
            e.setDroppedExp(0);
            e.getDrops().clear();
            e.getEntity().remove();
        }
    }

    private void spawnPlagueCreeper(Location location, int level) {
        Creeper creeper = (Creeper) location.getWorld().spawnEntity(location, EntityType.CREEPER);
        creeper.setMetadata("plagueCarrier", new FixedMetadataValue(CrankedEnchants.getInstance(), level));
        creeper.setCustomName(ChatColor.LIGHT_PURPLE + "Plague Carrier");
        creeper.setCanPickupItems(false);
        creeper.setCustomNameVisible(true);
        creeper.setPowered(true);

        if (!creeper.isDead()) {
            Bukkit.getScheduler().runTaskLater(CrankedEnchants.getInstance(), creeper::remove, 600L);
        }
    }
}
