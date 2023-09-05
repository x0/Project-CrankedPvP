package net.crankedpvp.events.listeners;

import net.crankedpvp.crankedutils.utils.Arrow;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.events.EventsPlugin;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.World;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerTeleportEvent;

public class PlayerTeleportListener implements Listener {

    private final EventsPlugin plugin;
    public PlayerTeleportListener(EventsPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void playerTeleport(PlayerTeleportEvent event) {
        if(event.getFrom() == null || event.getTo() == null) return;

        World kothWorld = Bukkit.getWorld("world_koth");

        if(!event.getFrom().getWorld().equals(kothWorld) && event.getTo().getWorld().equals(kothWorld)) {
            if(!this.plugin.getWarpKothManager().isPlayerBannedFromWarpKoth(event.getPlayer())) {
                event.getPlayer().sendMessage(CC.translate("&5&lWarp Koth &8" + Arrow.arrow() + " &cYou are currently death banned from this warp!"));
                event.getPlayer().playSound(event.getPlayer().getLocation(), Sound.ANVIL_LAND, 1.0f, 1.0f);
                return;
            }
            this.plugin.getWarpKothManager().banPlayerFromWarpKoth(event.getPlayer());
            return;
        }

        if(event.getFrom().getWorld().equals(kothWorld) && !event.getTo().getWorld().equals(kothWorld)) {
            if(this.plugin.getWarpKothManager().getRecentlyDied().contains(event.getPlayer())) return;
            this.plugin.getWarpKothManager().unbanPlayerFromWarpKoth(event.getPlayer());
        }
    }
}
