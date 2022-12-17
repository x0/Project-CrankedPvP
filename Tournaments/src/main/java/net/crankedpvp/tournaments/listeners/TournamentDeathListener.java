package net.crankedpvp.tournaments.listeners;

import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.teams.TeamsAPI;
import net.crankedpvp.teams.struct.Team;
import net.crankedpvp.tournaments.CrankedTournaments;
import net.crankedpvp.tournaments.objects.TournamentMatch;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.potion.PotionEffectType;

public class TournamentDeathListener implements Listener {

    private final CrankedTournaments plugin;
    public TournamentDeathListener(CrankedTournaments plugin) {
        this.plugin = plugin;
    }

    private Player victim;

    @EventHandler
    public void tournamentDeathListener(PlayerDeathEvent event) {
        if(event.getEntity() == null || event.getEntity().getKiller() == null) return;
        Player victim = event.getEntity();
        Player attacker;

        if(plugin.getTournamentManager().getTournamentMatchList().size() < 1 || plugin.getTournamentManager().getTournamentMatchList().isEmpty()) return;


        if(plugin.getTournamentManager().getTournamentTeamSize() == 1) {
            for (int i = 0; i < plugin.getTournamentManager().getTournamentMatchList().size(); i++) {


                TournamentMatch tournamentMatch = plugin.getTournamentManager().getTournamentMatchList().get(i);
                if(TeamsAPI.getTeamLeader(tournamentMatch.getTeamOne()) == victim || TeamsAPI.getTeamLeader(tournamentMatch.getTeamTwo()) == victim) {


                    event.getDrops().clear();

                    if(TeamsAPI.getTeamLeader(tournamentMatch.getTeamOne()) == victim) {
                        attacker = tournamentMatch.getTeamTwo().getLeader();
                        tournamentMatch.setTeamOneLives(tournamentMatch.getTeamOneLives() - 1);
                    } else {
                        victim = tournamentMatch.getTeamTwo().getLeader();
                        attacker = tournamentMatch.getTeamOne().getLeader();
                        tournamentMatch.setTeamTwoLives(tournamentMatch.getTeamTwoLives() - 1);
                    }

                    Team victimTeam = TeamsAPI.getTeamFromPlayer(victim);
                    Team attackerTeam = TeamsAPI.getTeamFromPlayer(attacker);

                    for(Player player : plugin.getTournamentManager().getTournamentParticipants()) {
                        player.sendMessage(CC.translate("&6Tournaments &8| &7" + attacker.getName() + " &ehas beaten the player &7" + victim.getName() + " &ein a tournament match"));
                    }

                    tournamentMatch.getArena().reset();
                    plugin.getTournamentManager().getTournamentMatchList().remove(tournamentMatch);

                    if(plugin.getTournamentManager().getTeamQueue().contains(victimTeam))
                        plugin.getTournamentManager().getTeamQueue().removeFromQueue(victimTeam);
                    plugin.getTournamentManager().getTournamentParticipants().remove(victim);

                    attacker.teleport(plugin.getTournamentManager().getWaitingRoomLocation());
                    victim.sendMessage(CC.translate("&cYou have been eliminated from the tournament"));

                    if(plugin.getTournamentManager().getTeamQueue().contains(attackerTeam))
                        plugin.getTournamentManager().getTeamQueue().removeFromQueue(attackerTeam);
                    plugin.getTournamentManager().getTeamQueue().enqueue(attackerTeam);

                    plugin.getServer().getScheduler().runTaskLater(plugin, () -> {
                        plugin.getTournamentManager().putNextPlayersInArenas();
                    }, 20L);

                    emptyInventory(victim);
                    emptyInventory(attacker);
                }
            }
            return;
        }

        for(TournamentMatch tournamentMatch : plugin.getTournamentManager().getTournamentMatchList()) {
            if(TeamsAPI.getAllPlayersInTeam(tournamentMatch.getTeamOne()).contains(victim) || TeamsAPI.getAllPlayersInTeam(tournamentMatch.getTeamTwo()).contains(victim)) {
                event.getDrops().clear();

                Team attackerTeam;
                Team victimTeam;

                if(TeamsAPI.getAllPlayersInTeam(tournamentMatch.getTeamOne()).contains(victim)) {

                    attackerTeam = tournamentMatch.getTeamTwo();
                    victimTeam = tournamentMatch.getTeamOne();
                    tournamentMatch.setTeamOneLives(tournamentMatch.getTeamOneLives() - 1);

                    if(tournamentMatch.getTeamOneLives() == 0) {
                        finish(attackerTeam, victimTeam);
                        tournamentMatch.getArena().reset();
                        plugin.getTournamentManager().getTournamentMatchList().remove(tournamentMatch);
                    }


                    victim.teleport(plugin.getTournamentManager().getWaitingRoomLocation());
                    emptyInventory(victim);
                    for(Player player : plugin.getTournamentManager().getTournamentParticipants()) {
                        player.sendMessage(CC.translate("&6Tournaments &8| &7" + victim.getName() + " &ehas died while fighting &7" + attackerTeam.getLeader().getName() + "'s &eteam in the tournament"));
                        player.sendMessage(CC.translate("&6Tournaments &8| &eThere are &7" + tournamentMatch.getTeamOneLives() + " &eplayers remaining in their team"));
                    }

                } else {
                    attackerTeam = tournamentMatch.getTeamOne();
                    victimTeam = tournamentMatch.getTeamTwo();
                    tournamentMatch.setTeamTwoLives(tournamentMatch.getTeamTwoLives() - 1);


                    if(tournamentMatch.getTeamTwoLives() == 0) {
                        finish(attackerTeam, victimTeam);
                        tournamentMatch.getArena().reset();
                        plugin.getTournamentManager().getTournamentMatchList().remove(tournamentMatch);
                    }

                    victim.teleport(plugin.getTournamentManager().getWaitingRoomLocation());
                    emptyInventory(victim);
                    for(Player player : plugin.getTournamentManager().getTournamentParticipants()) {
                        player.sendMessage(CC.translate("&6Tournaments &8| &7" + victim.getName() + " &ehas died while fighting &7" + attackerTeam.getLeader().getName() + "'s &eteam in the tournament"));
                        player.sendMessage(CC.translate("&6Tournaments &8| &eThere are &7" + tournamentMatch.getTeamTwoLives() + " &eplayers remaining in their team"));
                    }
                }



            }

        }
    }

    private void finish(Team attackerTeam, Team victimTeam) {

        TeamsAPI.getAllPlayersInTeam(victimTeam).forEach(teamPlayer ->  {
            teamPlayer.teleport(Bukkit.getWorld("world").getSpawnLocation());
            plugin.getTournamentManager().getTournamentParticipants().remove(teamPlayer);
            emptyInventory(teamPlayer);
            teamPlayer.sendMessage(CC.translate("&cYou have been eliminated from the tournament"));
        });

        TeamsAPI.getAllPlayersInTeam(attackerTeam).forEach(teamPlayer -> {
            teamPlayer.teleport(plugin.getTournamentManager().getWaitingRoomLocation());
            emptyInventory(teamPlayer);
        });

        plugin.getTournamentManager().getTournamentParticipants().forEach(teamPlayer -> {
            teamPlayer.sendMessage(CC.translate("&6Tournaments &8| &7" + victimTeam.getLeader().getName() + " 's &eteam has &c&lLOST &eto &7" + attackerTeam.getLeader().getName() + "'s &eteam in the tournament"));
        });

        if(plugin.getTournamentManager().getTeamQueue().contains(victimTeam))
            plugin.getTournamentManager().getTeamQueue().removeFromQueue(victimTeam);
        plugin.getTournamentManager().getTeamParticipants().remove(victimTeam);

        if(plugin.getTournamentManager().getTeamQueue().contains(attackerTeam))
            plugin.getTournamentManager().getTeamQueue().removeFromQueue(attackerTeam);
        plugin.getTournamentManager().getTeamQueue().enqueue(attackerTeam);

        plugin.getServer().getScheduler().runTaskLater(plugin, () -> {
            plugin.getTournamentManager().putNextPlayersInArenas();
        }, 20L);

    }

    private void emptyInventory(Player player) {
        player.getInventory().clear();
        player.getInventory().setHelmet(null);
        player.getInventory().setChestplate(null);
        player.getInventory().setLeggings(null);
        player.getInventory().setBoots(null);
        player.removePotionEffect(PotionEffectType.SPEED);
    }


}
