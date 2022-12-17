package net.crankedpvp.tournaments.listeners;

import net.crankedpvp.crankedutils.utils.InventoryUtils;
import net.crankedpvp.tournaments.CrankedTournaments;
import net.crankedpvp.tournaments.managers.TournamentManager;
import net.crankedpvp.tournaments.objects.TournamentMatch;
import net.crankedpvp.tournaments.objects.TournamentPlayer;
import net.crankedpvp.tournaments.utils.Utils;
import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerKickEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.player.PlayerTeleportEvent;

public class PlayerQuitListener implements Listener {

    private final CrankedTournaments astroTournamentsPlugin;
    private final TournamentManager tournamentManager;

    public PlayerQuitListener(CrankedTournaments astroTournamentsPlugin) {
        this.astroTournamentsPlugin = astroTournamentsPlugin;
        this.tournamentManager = astroTournamentsPlugin.getTournamentManager();
    }

    @EventHandler
    public void playerQuitInTournament(PlayerQuitEvent event) {
        if (event.getPlayer() == null) return;
        TournamentPlayer player1 = tournamentManager.getTournamentPlayer(event.getPlayer().getUniqueId());
        TournamentPlayer player2;

        if (astroTournamentsPlugin.getTournamentManager().getTournamentMatchList().size() < 1) return;
        for (int i = 0; i < astroTournamentsPlugin.getTournamentManager().getTournamentMatchList().size(); i++) {
            TournamentMatch tournamentMatch = astroTournamentsPlugin.getTournamentManager().getTournamentMatchList().get(i);
            if (tournamentMatch.getPlayerOne() == player1 || tournamentMatch.getPlayerTwo() == player1) {

                player1.getPlayer().teleport(Bukkit.getWorld("world").getSpawnLocation(), PlayerTeleportEvent.TeleportCause.UNKNOWN);

                if (tournamentMatch.getPlayerOne() == player1) {
                    player2 = tournamentMatch.getPlayerTwo();
                } else {
                    player1 = tournamentMatch.getPlayerTwo();
                    player2 = tournamentMatch.getPlayerOne();
                }

                for (TournamentPlayer player : astroTournamentsPlugin.getTournamentManager().getTournamentParticipants()) {
                    player.getPlayer().sendMessage(Utils.fixColor("&cTournaments &8| &7" + player2.getPlayer().getName() + " &ehas beaten the player &7" + player1.getPlayer().getName() + " &ein a tournament match"));
                }

                tournamentMatch.getArena().reset();
                astroTournamentsPlugin.getTournamentManager().getTournamentMatchList().remove(tournamentMatch);

                if (astroTournamentsPlugin.getTournamentManager().getPlayerQueue().contains(player1))
                    astroTournamentsPlugin.getTournamentManager().getPlayerQueue().removeFromQueue(player1);
                astroTournamentsPlugin.getTournamentManager().getTournamentParticipants().remove(player1);

                player2.getPlayer().teleport(astroTournamentsPlugin.getTournamentManager().getWaitingRoomLocation(), PlayerTeleportEvent.TeleportCause.UNKNOWN);
                player1.getPlayer().sendMessage(Utils.fixColor("&cYou have been eliminated from the tournament"));

                if (astroTournamentsPlugin.getTournamentManager().getPlayerQueue().contains(player2))
                    astroTournamentsPlugin.getTournamentManager().getPlayerQueue().removeFromQueue(player2);
                astroTournamentsPlugin.getTournamentManager().getPlayerQueue().enqueue(player2);

                astroTournamentsPlugin.getServer().getScheduler().runTaskLater(astroTournamentsPlugin, () -> {
                    astroTournamentsPlugin.getTournamentManager().putNextPlayersInArenas();
                }, 20L);

                InventoryUtils.clearInventory(player1.getPlayer());
                InventoryUtils.clearInventory(player2.getPlayer());

                return;
            }
        }

        if (astroTournamentsPlugin.getTournamentManager().getTournamentParticipants().contains(player1)) {

            player1.getPlayer().teleport(Bukkit.getWorld("world").getSpawnLocation(), PlayerTeleportEvent.TeleportCause.UNKNOWN);
            if (astroTournamentsPlugin.getTournamentManager().getPlayerQueue().contains(player1))
                astroTournamentsPlugin.getTournamentManager().getPlayerQueue().removeFromQueue(player1);
            astroTournamentsPlugin.getTournamentManager().getTournamentParticipants().remove(player1);
        }
    }

    @EventHandler
    public void playerKickInTournament(PlayerKickEvent event) {
        if (event.getPlayer() == null) return;
        TournamentPlayer player1 = tournamentManager.getTournamentPlayer(event.getPlayer().getUniqueId());
        TournamentPlayer player2;

        if (astroTournamentsPlugin.getTournamentManager().getTournamentMatchList().size() < 1) return;
        for (TournamentMatch tournamentMatch : astroTournamentsPlugin.getTournamentManager().getTournamentMatchList()) {
            if (tournamentMatch.getPlayerOne() == player1 || tournamentMatch.getPlayerTwo() == player1) {

                player1.getPlayer().teleport(Bukkit.getWorld("world").getSpawnLocation(), PlayerTeleportEvent.TeleportCause.UNKNOWN);

                if (tournamentMatch.getPlayerOne() == player1) {
                    player2 = tournamentMatch.getPlayerTwo();
                } else {
                    player1 = tournamentMatch.getPlayerTwo();
                    player2 = tournamentMatch.getPlayerOne();
                }

                for (TournamentPlayer player : astroTournamentsPlugin.getTournamentManager().getTournamentParticipants()) {
                    player.getPlayer().sendMessage(Utils.fixColor("&c&lCrankedTournaments &8| &7" + player2.getPlayer().getName() + " &ehas beaten the player &7" + player1.getPlayer().getName() + " &ein a tournament match"));
                }

                tournamentMatch.getArena().reset();
                astroTournamentsPlugin.getTournamentManager().getTournamentMatchList().remove(tournamentMatch);

                if (astroTournamentsPlugin.getTournamentManager().getPlayerQueue().contains(player1))
                    astroTournamentsPlugin.getTournamentManager().getPlayerQueue().removeFromQueue(player1);
                astroTournamentsPlugin.getTournamentManager().getTournamentParticipants().remove(player1);

                player2.getPlayer().teleport(astroTournamentsPlugin.getTournamentManager().getWaitingRoomLocation(), PlayerTeleportEvent.TeleportCause.UNKNOWN);
                player1.getPlayer().sendMessage(Utils.fixColor("&cYou have been eliminated from the tournament"));

                if (astroTournamentsPlugin.getTournamentManager().getPlayerQueue().contains(player2))
                    astroTournamentsPlugin.getTournamentManager().getPlayerQueue().removeFromQueue(player2);
                astroTournamentsPlugin.getTournamentManager().getPlayerQueue().enqueue(player2);

                astroTournamentsPlugin.getServer().getScheduler().runTaskLater(astroTournamentsPlugin, () -> {
                    astroTournamentsPlugin.getTournamentManager().putNextPlayersInArenas();
                }, 20L);

                InventoryUtils.clearInventory(player1.getPlayer());
                InventoryUtils.clearInventory(player2.getPlayer());

                return;
            }
        }

        if (astroTournamentsPlugin.getTournamentManager().getTournamentParticipants().contains(player1)) {

            player1.getPlayer().teleport(Bukkit.getWorld("world").getSpawnLocation(), PlayerTeleportEvent.TeleportCause.UNKNOWN);
            if (astroTournamentsPlugin.getTournamentManager().getPlayerQueue().contains(player1))
                astroTournamentsPlugin.getTournamentManager().getPlayerQueue().removeFromQueue(player1);
            astroTournamentsPlugin.getTournamentManager().getTournamentParticipants().remove(player1);
        }
    }

    @EventHandler
    public void onKickWaiting(PlayerKickEvent event) {
        TournamentPlayer player = CrankedTournaments.instance.getTournamentManager().getTournamentPlayer(event.getPlayer().getUniqueId());
        if (player.isInTournament()) {
            player.leaveTournament();
        }
    }

    @EventHandler
    public void onQuitWaiting(PlayerQuitEvent event) {
        TournamentPlayer player = CrankedTournaments.instance.getTournamentManager().getTournamentPlayer(event.getPlayer().getUniqueId());
        if (player.isInTournament()) {
            player.leaveTournament();
        }
    }


}
