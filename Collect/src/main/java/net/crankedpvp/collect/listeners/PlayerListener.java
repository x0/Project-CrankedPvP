package net.crankedpvp.collect.listeners;

import net.crankedpvp.collect.CollectPlugin;
import net.crankedpvp.collect.struct.PlayerCollect;
import net.crankedpvp.crankedutils.utils.Arrow;
import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerLoginEvent;

public class PlayerListener implements Listener {
    @EventHandler
    public void onJoin(PlayerLoginEvent e) {
        PlayerCollect playerCollect = CollectPlugin.getInstance().getCollectManager().getOrCreate(e.getPlayer().getUniqueId().toString());
        if (playerCollect.getCategories().isEmpty()) return;
        Bukkit.getScheduler().runTaskLaterAsynchronously(CollectPlugin.getInstance(), () -> {
            e.getPlayer().sendMessage(CC.translate("&b&lCollect &8" + Arrow.arrow() + "&7 You have items in your &b\"/collect\"&7, make sure to claim the before they expire!"));
            e.getPlayer().playSound(e.getPlayer().getLocation(), Sound.NOTE_PLING, 10, 10);
        }, 100L);
    }
}
