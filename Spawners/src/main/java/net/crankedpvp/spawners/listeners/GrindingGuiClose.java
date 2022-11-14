package net.crankedpvp.spawners.listeners;

import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.spawners.SpawnerPlugin;
import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public class GrindingGuiClose implements Listener {
    @EventHandler
    public void onClose(InventoryCloseEvent e) {
        if (SpawnerPlugin.getInstance().getWaitingForAfkGrindingVerification().contains(e.getPlayer().getUniqueId())) {
            Bukkit.getScheduler().runTaskLater(SpawnerPlugin.getInstance(), () -> {
                SpawnerPlugin.getInstance().getAfkGrinders().put(e.getPlayer().getUniqueId(), 1);
                SpawnerPlugin.getInstance().getWaitingForAfkGrindingVerification().remove(e.getPlayer().getUniqueId());
                e.getPlayer().sendMessage(CC.translate("&a&l(!)&a You have completed the anti afk grinding captcha! You can now enjoy grinding again."));
                e.getPlayer().closeInventory();
            }, 2L);
        }

    }


    @EventHandler
    public void cancelInteract(PlayerInteractEvent e) {
        if (SpawnerPlugin.getInstance().getWaitingForAfkGrindingVerification().contains(e.getPlayer().getUniqueId())) {
            e.setCancelled(true);
        }
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent e) {
        SpawnerPlugin.getInstance().getWaitingForAfkGrindingVerification().remove(e.getPlayer().getUniqueId());
        SpawnerPlugin.getInstance().getAfkGrinders().remove(e.getPlayer().getUniqueId());
    }
}
