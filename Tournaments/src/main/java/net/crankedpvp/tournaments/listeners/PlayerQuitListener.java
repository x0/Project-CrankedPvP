package net.crankedpvp.tournaments.listeners;

import net.crankedpvp.tournaments.CrankedTournaments;
import net.crankedpvp.tournaments.TournamentsAPI;
import net.crankedpvp.tournaments.objects.TournamentMatch;
import net.crankedpvp.tournaments.objects.TournamentTeam;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.potion.PotionEffectType;

public class PlayerQuitListener implements Listener {

    private final CrankedTournaments plugin;

    public PlayerQuitListener(CrankedTournaments plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void playerQuit(PlayerQuitEvent event) {
        if(event.getPlayer() == null) return;
        Player player = event.getPlayer();
        if(plugin.getTournamentManager().getTournamentMatchList().size() < 1) return;

        TournamentTeam tournamentTeam = TournamentsAPI.getTournamentTeamFromPlayer(player);
        if(tournamentTeam == null) {
            System.out.println(player.getName() + " is not fighting right now, returning");
            return;
        }

        if(tournamentTeam.isFighting()) {
            System.out.println("returning because the player is not fighting");
            return;
        }

        tournamentTeam.getTournamentPlayerFromPlayer(player).setDead(true);
        emptyInventory(player);

        if(tournamentTeam.getRemainingPlayersAmount() == 0) {
            TournamentTeam enemyTeam;
            for(TournamentMatch tournamentMatch : plugin.getTournamentManager().getTournamentMatchList()) {
                if(tournamentMatch.getTeamOne() == tournamentTeam) {
                    enemyTeam = tournamentMatch.getTeamTwo();
                } else if(tournamentMatch.getTeamTwo() == tournamentTeam) {
                    enemyTeam = tournamentMatch.getTeamOne();
                }
            }


        }
    }

        /*
        for(TournamentMatch tournamentMatch : plugin.getTournamentManager().getTournamentMatchList()) {
            /*
            if(plugin.getTournamentManager().getTournamentTeamSize() == 1) {
                if(tournamentMatch.getTeamOne().getTournamentTeamLeader().equals(player1) || tournamentMatch.getTeamTwo().getTournamentTeamLeader().equals(player1)) {

                    player1.teleport(plugin.getLocationFromString(plugin.getConfig().getString("Spawn")));

                    if(tournamentMatch.getTeamOne().getTournamentTeamLeader().equals(player1)) {
                        player2 = tournamentMatch.getTeamTwo().getTournamentTeamLeader();
                    } else {
                        player1 = tournamentMatch.getTeamTwo().getTournamentTeamLeader();
                        player2 = tournamentMatch.getTeamOne().getTournamentTeamLeader();
                    }

                    for(Player player : plugin.getTournamentManager().getTournamentParticipants()) {
                        player.sendMessage(CC.translate("&6Tournaments &8| &7" + player2.getName() + " &ehas beaten the player &7" + player1.getName() + " &ein a tournament match"));
                    }

                    tournamentMatch.getArena().reset();
                    plugin.getTournamentManager().getTournamentMatchList().remove(tournamentMatch);

                    TournamentTeam playerOneTeam = TournamentsAPI.getTournamentTeamFromPlayer(player1);
                    if(plugin.getTournamentManager().getTeamQueue().contains(playerOneTeam))
                        plugin.getTournamentManager().getTeamQueue().removeFromQueue(playerOneTeam);
                    plugin.getTournamentManager().getTournamentParticipants().remove(player1);

                    player2.teleport(plugin.getTournamentManager().getWaitingRoomLocation());
                    player1.sendMessage(CC.translate("&cYou have been eliminated from the tournament"));

                    TournamentTeam playerTwoTeam = TournamentsAPI.getTournamentTeamFromPlayer(player2);
                    if(plugin.getTournamentManager().getTeamQueue().contains(playerTwoTeam))
                        plugin.getTournamentManager().getTeamQueue().removeFromQueue(playerTwoTeam);
                    plugin.getTournamentManager().getTeamQueue().enqueue(playerTwoTeam);

                    plugin.getServer().getScheduler().runTaskLater(plugin, () -> {
                        plugin.getTournamentManager().putNextPlayersInArenas();
                    }, 20L);

                    emptyInventory(player1);
                    emptyInventory(player2);

                    return;
                }

                if(plugin.getTournamentManager().getTournamentParticipants().contains(player1)) {

                    player1.teleport(plugin.getLocationFromString(plugin.getConfig().getString("Spawn")));
                    if(plugin.getTournamentManager().getTeamQueue().contains(TournamentsAPI.getTournamentTeamFromPlayer(player1)))
                        plugin.getTournamentManager().getTeamQueue().removeFromQueue(TournamentsAPI.getTournamentTeamFromPlayer(player1));
                    plugin.getTournamentManager().getTournamentParticipants().remove(player1);
                }
                return;
            }


            if(tournamentMatch.getTeamOne().getTournamentPlayersAsPlayers().contains(player) || tournamentMatch.getTeamTwo().getTournamentPlayersAsPlayers().contains(player)) {

                TournamentTeam winTeam;
                TournamentTeam loseTeam;
                if(tournamentMatch.getTeamOne().getTournamentPlayersAsPlayers().contains(player)) {
                    winTeam = tournamentMatch.getTeamTwo();
                    loseTeam = tournamentMatch.getTeamOne();
                } else {
                    winTeam = tournamentMatch.getTeamOne();
                    loseTeam = tournamentMatch.getTeamTwo();
                }

                for(Player loopPlayer : plugin.getTournamentManager().getTournamentParticipants()) {
                    loopPlayer.sendMessage(CC.translate("&6Tournaments &8| &7" + loseTeam.getTournamentTeamLeader().getName() + "'s &eteam has quit while fighting &7" + winTeam.getTournamentTeamLeader().getName() + "'s &eteam in a tournament match"));
                }

                tournamentMatch.getArena().reset();
                plugin.getTournamentManager().getTournamentMatchList().remove(tournamentMatch);

                if(plugin.getTournamentManager().getTeamQueue().contains(loseTeam))
                    plugin.getTournamentManager().getTeamQueue().removeFromQueue(loseTeam);

                if(plugin.getTournamentManager().getTeamQueue().contains(winTeam))
                    plugin.getTournamentManager().getTeamQueue().removeFromQueue(winTeam);
                plugin.getTournamentManager().getTeamQueue().enqueue(winTeam);

                loseTeam.getTournamentPlayersAsPlayers().forEach(teamPlayer -> {
                    plugin.getTournamentManager().getTournamentParticipants().remove(teamPlayer);
                    teamPlayer.teleport(plugin.getLocationFromString(plugin.getConfig().getString("Spawn")));
                    teamPlayer.sendMessage(CC.translate("&cYou have been eliminated from the tournament"));
                    emptyInventory(teamPlayer);
                });
                winTeam.getTournamentPlayersAsPlayers().forEach(teamPlayer -> {
                    teamPlayer.teleport(plugin.getTournamentManager().getWaitingRoomLocation());
                    teamPlayer.sendMessage(CC.translate("&aYour team is in the next round of the tournament"));
                    emptyInventory(teamPlayer);
                });

                plugin.getTournamentManager().getTeamParticipants().remove(loseTeam);
                plugin.getServer().getScheduler().runTaskLater(plugin, () -> {
                    plugin.getTournamentManager().putNextPlayersInArenas();
                }, 20L);


                return;
            }


        }
    }
    */

    private void emptyInventory(Player player) {
        player.getInventory().clear();
        player.getInventory().setHelmet(null);
        player.getInventory().setChestplate(null);
        player.getInventory().setLeggings(null);
        player.getInventory().setBoots(null);
        player.removePotionEffect(PotionEffectType.SPEED);
    }

}
