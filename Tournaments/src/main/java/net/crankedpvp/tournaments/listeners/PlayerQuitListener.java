package net.crankedpvp.tournaments.listeners;

import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import net.crankedpvp.teams.TeamsAPI;
import net.crankedpvp.teams.struct.Team;
import net.crankedpvp.tournaments.CrankedTournaments;
import net.crankedpvp.tournaments.api.TournamentAPI;
import net.crankedpvp.tournaments.objects.TournamentMatch;
import org.bukkit.Bukkit;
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
        Player player1 = event.getPlayer();
        Player player2;

        if(plugin.getTournamentManager().getTournamentMatchList().size() < 1) return;
        for (int i = 0; i < plugin.getTournamentManager().getTournamentMatchList().size(); i++) {
            TournamentMatch tournamentMatch = plugin.getTournamentManager().getTournamentMatchList().get(i);            if(plugin.getTournamentManager().getTournamentTeamSize() == 1) {
                if(tournamentMatch.getTeamOne().getLeader().equals(player1) || tournamentMatch.getTeamTwo().getLeader().equals(player1)) {

                    player1.teleport(Bukkit.getWorld("world").getSpawnLocation());

                    if(tournamentMatch.getTeamOne().getLeader().equals(player1)) {
                        player2 = tournamentMatch.getTeamTwo().getLeader();
                    } else {
                        player1 = tournamentMatch.getTeamTwo().getLeader();
                        player2 = tournamentMatch.getTeamOne().getLeader();
                    }

                    for(Player player : plugin.getTournamentManager().getTournamentParticipants()) {
                        player.sendMessage(CC.translate("&6&lTournaments &8➥ &eThe player &6" + player2.getName() + " &ehas beaten &6" + player1.getName() + " &ein a tournament match"));
                    }

                    tournamentMatch.getArena().reset();
                    plugin.getTournamentManager().getTournamentMatchList().remove(tournamentMatch);

                    Team playerOneTeam = TeamsAPI.getTeamFromPlayer(player1);
                    if(plugin.getTournamentManager().getTeamQueue().contains(playerOneTeam))
                        plugin.getTournamentManager().getTeamQueue().removeFromQueue(playerOneTeam);
                    plugin.getTournamentManager().getTournamentParticipants().remove(player1);

                    player2.teleport(plugin.getTournamentManager().getWaitingRoomLocation());
                    player1.sendMessage(CC.translate("&cYou have been eliminated from the tournament"));

                    Team playerTwoTeam = TeamsAPI.getTeamFromPlayer(player2);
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

                    player1.teleport(Bukkit.getWorld("world").getSpawnLocation());
                    if(plugin.getTournamentManager().getTeamQueue().contains(TeamsAPI.getTeamFromPlayer(player1)))
                        plugin.getTournamentManager().getTeamQueue().removeFromQueue(TeamsAPI.getTeamFromPlayer(player1));
                    plugin.getTournamentManager().getTournamentParticipants().remove(player1);
                }
                return;
            }
            if(TeamsAPI.getAllPlayersInTeam(tournamentMatch.getTeamOne()).contains(player1) || TeamsAPI.getAllPlayersInTeam(tournamentMatch.getTeamTwo()).contains(player1)) {

                Team winTeam;
                Team loseTeam;
                if(TeamsAPI.getAllPlayersInTeam(tournamentMatch.getTeamOne()).contains(player1)) {
                    winTeam = tournamentMatch.getTeamTwo();
                    loseTeam = tournamentMatch.getTeamOne();
                } else {
                    winTeam = tournamentMatch.getTeamOne();
                    loseTeam = tournamentMatch.getTeamTwo();
                }

                for(Player player : plugin.getTournamentManager().getTournamentParticipants()) {
                    player.sendMessage(CC.translate("&6Tournaments &8| &7" + loseTeam.getLeader().getName() + "'s &eteam has quit while fighting &7" + winTeam.getLeader().getName() + "'s &eteam in a tournament match"));
                }

                tournamentMatch.getArena().reset();
                plugin.getTournamentManager().getTournamentMatchList().remove(tournamentMatch);

                if(plugin.getTournamentManager().getTeamQueue().contains(loseTeam))
                    plugin.getTournamentManager().getTeamQueue().removeFromQueue(loseTeam);

                if(plugin.getTournamentManager().getTeamQueue().contains(winTeam))
                    plugin.getTournamentManager().getTeamQueue().removeFromQueue(winTeam);
                plugin.getTournamentManager().getTeamQueue().enqueue(winTeam);

                TeamsAPI.getAllPlayersInTeam(loseTeam).forEach(teamPlayer -> {
                    plugin.getTournamentManager().getTournamentParticipants().remove(teamPlayer);
                    teamPlayer.teleport(Bukkit.getWorld("world").getSpawnLocation());
                    teamPlayer.sendMessage(CC.translate("&cYou have been eliminated from the tournament"));
                    emptyInventory(teamPlayer);
                });
                TeamsAPI.getAllPlayersInTeam(winTeam).forEach(teamPlayer -> {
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

    private void emptyInventory(Player player) {
        player.getInventory().clear();
        player.getInventory().setHelmet(null);
        player.getInventory().setChestplate(null);
        player.getInventory().setLeggings(null);
        player.getInventory().setBoots(null);
        PotionEffectUtils.clearPlayerEffects(player);
        PotionEffectUtils.bless(player);
    }

}
