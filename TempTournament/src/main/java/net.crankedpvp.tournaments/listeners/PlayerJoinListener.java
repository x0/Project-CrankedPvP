package net.crankedpvp.tournaments.listeners;

import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.InventoryUtils;
import net.crankedpvp.tournaments.CrankedTournaments;
import net.crankedpvp.tournaments.objects.TournamentPlayer;
import net.crankedpvp.tournaments.utils.Utils;
import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerTeleportEvent;

public class PlayerJoinListener implements Listener {
    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        TournamentPlayer player = CrankedTournaments.instance.getTournamentManager().getTournamentPlayer(event.getPlayer().getUniqueId());
        if (player.isInTournament()) {
            InventoryUtils.clearInventory(player.getPlayer());
            player.getPlayer().teleport(Bukkit.getWorld("world").getSpawnLocation(), PlayerTeleportEvent.TeleportCause.UNKNOWN);
            player.getPlayer().sendMessage(CC.translate("&c&l(!)&c An error occured when leaving the tournament, your inventory has been cleared and you have been teleported to /spawn."));
            player.setInTournament(false);
        }
    }
}
