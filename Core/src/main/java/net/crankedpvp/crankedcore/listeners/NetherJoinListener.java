package net.crankedpvp.crankedcore.listeners;

import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.WorldGuardUtils;
import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerTeleportEvent;

public class NetherJoinListener implements Listener {
    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        if (event.getPlayer().getWorld().getName().equals("world_nether") && WorldGuardUtils.canPvPInRegion(event.getPlayer()) && !event.getPlayer().hasPermission("cranked.staff")) {
            event.getPlayer().teleport(Bukkit.getWorld("world").getSpawnLocation(), PlayerTeleportEvent.TeleportCause.UNKNOWN);
            event.getPlayer().sendMessage(CC.translate("&c&l(!) &cYou have been force teleported to spawn due to logging out in the nether warzone."));
        }
    }
}
