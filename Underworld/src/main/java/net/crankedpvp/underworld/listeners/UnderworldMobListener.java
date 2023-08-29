package net.crankedpvp.underworld.listeners;

import net.crankedpvp.bosses.BossPlugin;
import net.crankedpvp.bosses.events.BossDeathEvent;
import net.crankedpvp.bosses.struct.Boss;
import net.crankedpvp.bosses.struct.BossManager;
import net.crankedpvp.crankedutils.CrankedUtils;
import net.crankedpvp.crankedutils.utils.*;
import net.crankedpvp.leaderboards.LeaderboardsAPI;
import net.crankedpvp.shards.ShardsAPI;
import net.crankedpvp.underworld.UnderworldPlugin;
import net.crankedpvp.underworld.struct.config.ConfigManager;
import net.crankedpvp.underworld.struct.levels.UnderworldLevel;
import net.crankedpvp.underworld.struct.levels.UnderworldLevelManager;
import net.crankedpvp.underworld.struct.mobs.UnderworldBoss;
import net.crankedpvp.underworld.struct.player.UnderworldPlayer;
import net.crankedpvp.underworld.struct.player.UnderworldPlayerManager;
import net.crankedpvp.underworld.struct.wavespawner.WaveSpawner;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityTargetLivingEntityEvent;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

import static net.crankedpvp.underworld.UnderworldPlugin.UNDERWORLD_WORLD_NAME;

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

        double exp = underworldBoss.getRandomUnderworldEXPAmount(highestDmgPlayer);
        List<Player> topPlayerDamage = this.bossManager.getBossInfo(event.getEntity()).getTop3HighestDamage();

        for (Player player : topPlayerDamage) {
            if (player == null) continue;
            if (!player.isOnline()) continue;
            UnderworldPlayer underworldPlayer = this.underworldPlayerManager.getOrCreate(player);
            UnderworldLevel underworldLevel = this.underworldLevelManager.getFromCache(underworldPlayer.getNextLevel());

            int shardAmount = ThreadLocalRandom.current().nextInt(4, 12) + 8 * (underworldBoss.getWaveSpawnerTier().ordinal() + 1);
            ShardsAPI.addShards(player, shardAmount);
            if (player.isOnline() && underworldPlayer.isInUnderworld()) {
                DamageIndicatorsUtil.showToPlayer(event.getEntity(), player, CC.translate("&a&l+" + NumberUtils.formatMoney(exp) + " EXP"));
                DamageIndicatorsUtil.showToPlayer(event.getEntity(), player, CC.translate("&b&l+" + shardAmount + "&3&l♦"));
            }

            underworldPlayer.addMobKill();
            underworldPlayer.updatePlayerExpAndLevel(underworldLevel, exp);

            if (underworldPlayer.getLevel() == UnderworldPlugin.getInstance().getConfigManager().getConfig(ConfigManager.ConfigFile.SETTINGS).getInt("underworld.max-level")) {
                ActionBarUtils actionBarUtils = new ActionBarUtils(CC.translate("&cYou have reached the maximum currently available level"));
                actionBarUtils.sendToPlayer(player);
            }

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

    @EventHandler(priority = EventPriority.LOW)
    public void onUnderworldMobDamageWithoutUnderworldSword(EntityDamageByEntityEvent event) {
        if (!event.getDamager().getLocation().getWorld().getName().equals(UNDERWORLD_WORLD_NAME)) return;
        if (!BossPlugin.getInstance().getBossManager().isBoss(event.getEntity())) return;

        Boss boss = BossPlugin.getInstance().getBossManager().getBoss(event.getEntity());

        if (!(boss instanceof UnderworldBoss)) return;
        if (!(event.getDamager() instanceof Player)) return;

        Player player = (Player) event.getDamager();

        if (player.getInventory().getHeldItemSlot() == 0) return;

        CrankedUtils.getInstance().getDamageHandler().cancelDamage(event, "Not Hitting With Underworld Sword");
    }
}
