package net.crankedpvp.bosses.listeners;

import net.crankedpvp.bosses.BossAPI;
import net.crankedpvp.bosses.BossPlugin;
import net.crankedpvp.bosses.events.BossDeathEvent;
import net.crankedpvp.bosses.events.BossIncomingPlayerDamageEvent;
import net.crankedpvp.bosses.events.BossOutgoingPlayerDamageEvent;
import net.crankedpvp.bosses.events.BossSpawnEvent;
import net.crankedpvp.bosses.interfaces.WarzoneOnly;
import net.crankedpvp.bosses.language.Language;
import net.crankedpvp.bosses.struct.*;
import net.crankedpvp.crankedutils.utils.Arrow;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.FactionUtils;
import net.crankedpvp.crankedutils.utils.WorldGuardUtils;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.player.PlayerInteractEvent;

public class BossListeners implements Listener {

    private final BossManager bossManager;

    public BossListeners(BossPlugin plugin) {
        this.bossManager = plugin.getBossManager();
    }

    @EventHandler(priority = EventPriority.HIGH)
    public void onBossIncomingDamage(BossIncomingPlayerDamageEvent event) {
        LivingEntity bossEntity = event.getVictim();

        event.getBoss().onIncomingDamage(event.getDamageEvent(), bossEntity, event.getAttacker());

        double baseDamage = event.getDamageEvent().getFinalDamage();
        double damage = bossEntity.getHealth() - baseDamage >= 0 ? baseDamage : bossEntity.getHealth();

        this.bossManager.updateDamageDealtToBossByPlayer(event.getVictim(), event.getAttacker(), damage);
        event.getBoss().updateBossDisplayNameAndHealthDisplay(bossEntity, bossEntity.getHealth() - damage);
    }

    @EventHandler(priority = EventPriority.HIGH)
    public void onBossOutgoingDamage(BossOutgoingPlayerDamageEvent event) {
        event.getBoss().onOutgoingDamage(event.getDamageEvent(), event.getAttacker(), event.getVictim());
    }

    @EventHandler
    public void onBossSpawn(BossSpawnEvent event) {
        this.bossManager.addBossToCache(event.getEntity(), event.getBoss());
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onBossDeath(BossDeathEvent event) {
        BossInfo bossInfo = this.bossManager.getBossInfo(event.getEntity());
        bossInfo.getBoss().handleBossDeath(event, bossInfo);
        this.bossManager.removeBossFromCache(event.getEntity());
        for (BossAbility bossAbility : bossInfo.getBoss().getBossAbilities()) {
            bossAbility.removeFromCooldownCache(event.getEntity());
        }
    }

    @EventHandler(priority = EventPriority.HIGH)
    public void onBossEggClick(PlayerInteractEvent event) {
        if (event.getAction() != Action.RIGHT_CLICK_BLOCK) return;
        BossAPI.getBossFromEgg(event.getItem()).ifPresent(boss -> {
            event.setCancelled(true);
            Location clickedLocation = event.getClickedBlock().getLocation();
            if(boss instanceof WarzoneOnly) {
                if (!WorldGuardUtils.getRegionName(clickedLocation).equals("spawn_warzone") || !clickedLocation.getWorld().getName().equals("world")) {
                    Language.SPAWN_BOSS_IN_WARZONE.send(event.getPlayer());
                    return;
                }
                if (!FactionUtils.isWarZone(clickedLocation)) {
                    Language.SPAWN_BOSS_IN_WARZONE.send(event.getPlayer());
                    return;
                }
            }

            if(!WorldGuardUtils.canPvPInRegion(clickedLocation)) {
                Language.SPAWN_BOSS_IN_WARZONE.send(event.getPlayer());
                return;
            }

            if(this.bossManager.getAliveBossesAmount() >= Integer.parseInt(Language.MAX_BOSSES.getValue())) {
                Language.TOO_MANY_BOSSES.send(event.getPlayer());
                return;
            }

            if (BossAPI.isOnBossPlaceCooldown(event.getPlayer())) {
                event.getPlayer().sendMessage(CC.translate("&4&lBoss " + Arrow.arrow() + " &7You cannot place another boss egg for now"));
                return;
            }

            BossAPI.registerBossPlaceCooldown(event.getPlayer());

            event.getPlayer().setItemInHand(ItemUtils.decreaseItemStackAmountByOne(event.getItem()));
            boss.spawnBoss(event.getClickedBlock().getLocation().add(0.5, 1, 0.5));
        });
    }

    @EventHandler
    public void onBossDeath(EntityDeathEvent event) {
        if (!this.bossManager.isBoss(event.getEntity())) return;
        event.getDrops().clear();
        Player killer = event.getEntity().getKiller();
        Boss boss = this.bossManager.getBoss(event.getEntity());
        BossDeathEvent bossDeathEvent = new BossDeathEvent(boss, event.getEntity(), killer);
        Bukkit.getPluginManager().callEvent(bossDeathEvent);
    }


    @EventHandler
    public void onBossDamage(EntityDamageEvent event) {
        if (!this.bossManager.isBoss(event.getEntity())) return;

        LivingEntity entity = (LivingEntity) event.getEntity();
        Boss boss = this.bossManager.getBoss(entity);
        BossAttributes attributes = boss.getAttributes();

        if(attributes == null) return;
        switch (event.getCause()) {
            case FALL:
                if(attributes.isImmuneToFallDamage()) event.setCancelled(true);
                break;
            case FIRE:
            case LAVA:
                if (attributes.isImmuneToFireDamage()) event.setCancelled(true);
                break;
            case MAGIC:
                if (attributes.isImmuneToMagicDamage()) event.setCancelled(true);
                break;
            case PROJECTILE:
                if (attributes.isImmuneToProjectileDamage()) event.setCancelled(true);
                break;
        }
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onBossDamagedByPlayer(EntityDamageByEntityEvent event) {
        if (!this.bossManager.isBoss(event.getEntity())) return;
        if (!(event.getDamager() instanceof Player)) return;

        if (event.isCancelled()) return;

        Player player = ((Player) event.getDamager());
        LivingEntity entity = (LivingEntity) event.getEntity();
        Boss boss = this.bossManager.getBoss(entity);

        BossIncomingPlayerDamageEvent bossIncomingPlayerDamageEvent = new BossIncomingPlayerDamageEvent(boss, entity, player, event);
        Bukkit.getPluginManager().callEvent(bossIncomingPlayerDamageEvent);
    }

    @EventHandler(priority = EventPriority.HIGH)
    public void onBossDamageToPlayer(EntityDamageByEntityEvent event) {
        if (!this.bossManager.isBoss(event.getDamager())) return;
        if (!(event.getEntity() instanceof Player)) return;

        Player player = ((Player) event.getEntity());
        LivingEntity entity = (LivingEntity) event.getDamager();
        Boss boss = this.bossManager.getBoss(entity);

        BossOutgoingPlayerDamageEvent bossOutgoingPlayerDamageEvent = new BossOutgoingPlayerDamageEvent(boss, entity, player, event);
        Bukkit.getPluginManager().callEvent(bossOutgoingPlayerDamageEvent);
    }
}
