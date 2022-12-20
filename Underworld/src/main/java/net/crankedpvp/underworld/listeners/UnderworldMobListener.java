package net.crankedpvp.underworld.listeners;

import net.crankedpvp.bosses.BossPlugin;
import net.crankedpvp.bosses.events.BossDeathEvent;
import net.crankedpvp.bosses.struct.Boss;
import net.crankedpvp.bosses.struct.BossManager;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.DamageIndicatorsUtil;
import net.crankedpvp.crankedutils.utils.NumberUtils;
import net.crankedpvp.crankedutils.utils.SoundUtils;
import net.crankedpvp.leaderboards.LeaderboardsAPI;
import net.crankedpvp.shards.ShardsAPI;
import net.crankedpvp.underworld.UnderworldPlugin;
import net.crankedpvp.underworld.struct.events.UnderworldPlayerLevelUpEvent;
import net.crankedpvp.underworld.struct.levels.UnderworldLevel;
import net.crankedpvp.underworld.struct.levels.UnderworldLevelManager;
import net.crankedpvp.underworld.struct.player.UnderworldPlayer;
import net.crankedpvp.underworld.struct.player.UnderworldPlayerManager;
import net.crankedpvp.underworld.struct.mobs.UnderworldBoss;
import net.crankedpvp.underworld.struct.wavespawner.WaveSpawner;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityTargetLivingEntityEvent;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class UnderworldMobListener implements Listener {

    private final UnderworldPlayerManager underworldPlayerManager;
    private final UnderworldLevelManager underworldLevelManager;
    private final BossManager bossManager;

    public UnderworldMobListener(UnderworldPlugin plugin) {
        this.underworldPlayerManager = plugin.getUnderworldPlayerManager();
        this.underworldLevelManager = plugin.getUnderworldLevelManager();
        this.bossManager = BossPlugin.getInstance().getBossManager();
    }

    @EventHandler(priority = EventPriority.LOW)
    public void onBossKill(BossDeathEvent event) {
        if (!(event.getBoss() instanceof UnderworldBoss)) return;
        if(event.getKiller() != null) {
            LeaderboardsAPI.getPlayerStats(event.getKiller().getUniqueId()).incrementUnderworldMobsKilled();
        }

        UnderworldBoss underworldBoss = ((UnderworldBoss) event.getBoss());

        if (underworldBoss.getWaveSpawner(event.getEntity()) == null) return;

        WaveSpawner waveSpawner = underworldBoss.getWaveSpawner(event.getEntity());
        Player highestDmgPlayer = BossPlugin.getInstance().getBossManager().getBossInfo(event.getEntity()).getHighestDamage();
        waveSpawner.addToCanCollectReward(highestDmgPlayer);

        underworldBoss.removeFromCache(event.getEntity());

        if (event.getKiller() == null) return;

        double exp = ThreadLocalRandom.current().nextDouble(underworldBoss.getMinExp(), underworldBoss.getMaxExp());
        List<Player> topPlayerDamage = this.bossManager.getBossInfo(event.getEntity()).getTop3HighestDamage();

        for (Player player : topPlayerDamage) {
            if (player == null) continue;
            if (!player.isOnline()) continue;
            UnderworldPlayer underworldPlayer = this.underworldPlayerManager.getOrCreate(player);
            UnderworldLevel underworldLevel = this.underworldLevelManager.getFromCache(underworldPlayer.getNextLevel());

            int shardAmount = ThreadLocalRandom.current().nextInt(15, 20) + 6 * (underworldBoss.getWaveSpawnerTier().ordinal() + 1);
            ShardsAPI.addShards(player, shardAmount);
            if (player.isOnline() && underworldPlayer.isInUnderworld()) {
                DamageIndicatorsUtil.showToPlayer(event.getEntity(), player, CC.translate("&a&l+" + NumberUtils.formatMoney(exp) + " EXP"));
                DamageIndicatorsUtil.showToPlayer(event.getEntity(), player, CC.translate("&b&l+" + shardAmount + "&3&l♦"));
            }

            underworldPlayer.addMobKill();
            this.updatePlayerExpAndLevel(underworldPlayer, underworldLevel, exp);

            SoundUtils.playSuccessSound(player);
        }

        if (!topPlayerDamage.contains(event.getKiller()))
            event.getKiller().sendMessage(CC.translate("&4&lUnderworld &8➥ &7You did not do enough &cdamage&7 to this mob to receive a &creward&7."));
    }

    @EventHandler
    public void onBossTarget(EntityTargetLivingEntityEvent event) {
        if (BossPlugin.getInstance().getBossManager().isBoss(event.getTarget()) && BossPlugin.getInstance().getBossManager().isBoss(event.getEntity()))
            event.setCancelled(true);
    }

    @EventHandler(priority = EventPriority.LOW)
    public void onUnderworldMobTargetPlayerWithLowerTier(EntityTargetLivingEntityEvent event) {
        if (!BossPlugin.getInstance().getBossManager().isBoss(event.getEntity())) return;

        Boss boss = BossPlugin.getInstance().getBossManager().getBoss(event.getEntity());

        if (!(boss instanceof UnderworldBoss)) return;
        if (!(event.getTarget() instanceof Player)) return;

        UnderworldBoss underworldBoss = ((UnderworldBoss) boss);
        UnderworldPlayer underworldPlayer = this.underworldPlayerManager.getOrCreate((Player) event.getTarget());

        if (underworldPlayer.getWaveSpawnerTier().isHigherOrEqualThan(underworldBoss.getWaveSpawnerTier())) return;

        event.setCancelled(true);
    }

    @EventHandler(priority = EventPriority.LOW)
    public void onUnderworldMobDamagedByPlayerWithLowerTier(EntityDamageByEntityEvent event) {
        if (!BossPlugin.getInstance().getBossManager().isBoss(event.getEntity())) return;

        Boss boss = BossPlugin.getInstance().getBossManager().getBoss(event.getEntity());

        if (!(boss instanceof UnderworldBoss)) return;
        if (!(event.getDamager() instanceof Player)) return;

        Player player = (Player) event.getDamager();
        UnderworldBoss underworldBoss = ((UnderworldBoss) boss);
        UnderworldPlayer underworldPlayer = this.underworldPlayerManager.getOrCreate(player);

        if (underworldPlayer.getWaveSpawnerTier().isHigherOrEqualThan(underworldBoss.getWaveSpawnerTier())) return;

        event.setCancelled(true);
        player.sendMessage(CC.translate("&4&lUnderworld &8➥ &7You are not a high enough tier to fight this mob."));
        player.getWorld().playSound(player.getLocation(), Sound.VILLAGER_NO, 1, 1);
    }


    public void updatePlayerExpAndLevel(UnderworldPlayer underworldPlayer, UnderworldLevel underworldLevel, double exp) {
        if (underworldPlayer.getLevel() == 100) return;
        double finalExp = underworldPlayer.getExp() + exp;
        double requiredExp = underworldLevel.getRequiredExp();

        if (finalExp >= requiredExp) {
            underworldPlayer.setExp(0);
            underworldPlayer.incrementLevel();

            UnderworldPlayerLevelUpEvent underworldPlayerLevelUpEvent = new UnderworldPlayerLevelUpEvent(underworldPlayer);
            Bukkit.getPluginManager().callEvent(underworldPlayerLevelUpEvent);

            if (this.underworldLevelManager.getFromCache(underworldPlayer.getLevel()).hasReward()) {
                underworldPlayer.addRewardToClaim(underworldPlayer.getLevel());
            }

            if (finalExp - requiredExp > 0) {
                this.updatePlayerExpAndLevel(underworldPlayer, this.underworldLevelManager.getFromCache(underworldPlayer.getNextLevel()), finalExp - requiredExp);
            }
            return;
        }

        underworldPlayer.setExp(finalExp);
    }
}
