package net.crankedpvp.bosses.listeners;

import net.crankedpvp.bosses.BossAPI;
import net.crankedpvp.bosses.BossPlugin;
import net.crankedpvp.bosses.events.BossDeathEvent;
import net.crankedpvp.bosses.events.BossSpawnEvent;
import net.crankedpvp.bosses.struct.BossManager;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import org.bukkit.Bukkit;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;

public class BossListeners implements Listener {

    private final BossManager bossManager;

    public BossListeners(BossPlugin plugin) {
        this.bossManager = plugin.getBossManager();
    }

    @EventHandler
    public void onBossEggClick(PlayerInteractEvent event) {
        BossAPI.getBossFromEgg(event.getItem()).ifPresent(boss -> {
            event.setCancelled(true);
            event.getPlayer().setItemInHand(ItemUtils.decreaseItemStackAmountByOne(event.getItem()));
            LivingEntity bossEntity = boss.spawnBoss(event.getClickedBlock().getLocation().add(0.5, 1, 0.5));
            BossSpawnEvent bossSpawnEvent = new BossSpawnEvent(boss, bossEntity);
            Bukkit.getPluginManager().callEvent(bossSpawnEvent);
        });
    }

    @EventHandler
    public void onBossDamagedByPlayer(EntityDamageByEntityEvent event) {

    }

    @EventHandler
    public void onBossSpawn(BossSpawnEvent event) {
        this.bossManager.addBossToCache(event.getEntity(), event.getBoss());
    }

    @EventHandler
    public void onBossDeath(BossDeathEvent event) {
        this.bossManager.removeBossFromCache(event.getEntity(), event.getBoss());
    }
}
