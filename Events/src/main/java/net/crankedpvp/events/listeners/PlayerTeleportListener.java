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
        if(event.getCause().equals(PlayerTeleportEvent.TeleportCause.ENDER_PEARL)) return;


        if(!event.getFrom().getWorld().getName().equals(EventsPlugin.WARP_KOTH_WORLD_NAME) && event.getTo().getWorld().getName().equals(EventsPlugin.WARP_KOTH_WORLD_NAME)) {

            if(!this.plugin.getWarpKothManager().isActive()) {
                if(!event.getPlayer().isOp()) {
                    event.setCancelled(true);
                    event.getPlayer().sendMessage(CC.translate("&5&lWarp Koth &8" + Arrow.arrow() + " &cThis koth is not currently active"));
                    event.getPlayer().playSound(event.getPlayer().getLocation(), Sound.ANVIL_LAND, 1.0f, 1.0f);
                } else {
                    event.getPlayer().sendMessage(CC.translate("&5&lWarp Koth &8" + Arrow.arrow() + " &cKoth is not active, but OPs bypass!"));
                    event.getPlayer().playSound(event.getPlayer().getLocation(), Sound.LEVEL_UP, 1.0f, 1.0f);
                }
                return;
            }

            if(this.plugin.getWarpKothManager().isPlayerBannedFromWarpKoth(event.getPlayer())) {
                if(!event.getPlayer().isOp()) {
                    event.setCancelled(true);
                    event.getPlayer().sendMessage(CC.translate("&5&lWarp Koth &8" + Arrow.arrow() + " &cYou are currently death banned from this warp!"));
                    event.getPlayer().playSound(event.getPlayer().getLocation(), Sound.ANVIL_LAND, 1.0f, 1.0f);
                } else {
                    event.getPlayer().sendMessage(CC.translate("&5&lWarp Koth &8" + Arrow.arrow() + " &cYou are deathbanned, but OPs bypass!"));
                    event.getPlayer().playSound(event.getPlayer().getLocation(), Sound.LEVEL_UP, 1.0f, 1.0f);
                }
                return;
            }
            this.plugin.getWarpKothManager().banPlayerFromWarpKoth(event.getPlayer());
            return;
        }

        if(event.getFrom().getWorld().getName().equals(EventsPlugin.WARP_KOTH_WORLD_NAME) && !event.getTo().getWorld().getName().equals(EventsPlugin.WARP_KOTH_WORLD_NAME)) {
            if(this.plugin.getWarpKothManager().getRecentlyDied().contains(event.getPlayer())) return;
            this.plugin.getWarpKothManager().unbanPlayerFromWarpKoth(event.getPlayer());
        }
    }
}
