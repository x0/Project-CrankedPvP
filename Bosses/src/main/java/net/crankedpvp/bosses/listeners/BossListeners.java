package net.crankedpvp.bosses.listeners;

import net.crankedpvp.bosses.BossAPI;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;

public class BossListeners implements Listener {

    @EventHandler
    public void onBossEggClick(PlayerInteractEvent event) {
        BossAPI.getBossFromEgg(event.getItem()).ifPresent(boss -> {
            event.setCancelled(true);
            boss.spawnBoss(event.getClickedBlock().getLocation().add(0, 2, 0));
            event.getPlayer().setItemInHand(ItemUtils.decreaseItemStackAmountByOne(event.getItem()));
        });
    }
}
