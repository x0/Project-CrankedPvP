package net.crankedpvp.tournaments.listeners;

import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.teams.TeamsAPI;
import net.crankedpvp.teams.struct.Team;
import net.crankedpvp.tournaments.CrankedTournaments;
import net.crankedpvp.tournaments.enums.TournamentType;
import net.crankedpvp.tournaments.objects.TournamentMatch;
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

    @EventHandler
    public void tournamentDeathListener(PlayerDeathEvent event) {
        if(event.getEntity() == null || event.getEntity().getKiller() == null) return;
        Player victim = event.getEntity();
        Player attacker;

        if(plugin.getTournamentManager().getTournamentMatchList().size() < 1) return;

        if(plugin.getTournamentManager().getTournamentType() == TournamentType.ONE_VS_ONE) {
            for(TournamentMatch tournamentMatch : plugin.getTournamentManager().getTournamentMatchList()) {
                if(TeamsAPI.getTeamLeader(tournamentMatch.getTeamOne()) == victim || TeamsAPI.getTeamLeader(tournamentMatch.getTeamTwo()) == victim) {



                    event.getDrops().clear();

                    if(TeamsAPI.getTeamLeader(tournamentMatch.getTeamOne()) == victim) {
                        attacker = tournamentMatch.getTeamTwo().getLeader();
                    } else {
                        victim = tournamentMatch.getTeamTwo().getLeader();
                        attacker = tournamentMatch.getTeamOne().getLeader();
                    }

                    Team victimTeam = TeamsAPI.getTeamFromPlayer(victim);
                    Team attackerTeam = TeamsAPI.getTeamFromPlayer(attacker);

                    for(Player player : plugin.getTournamentManager().getTournamentParticipants()) {
                        player.sendMessage(CC.translate("&6Tournaments &8| &7" + attacker.getName() + " &ehas beaten the player &7" + victim.getName() + " &ein a tournament match"));
                    }
                    ;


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
