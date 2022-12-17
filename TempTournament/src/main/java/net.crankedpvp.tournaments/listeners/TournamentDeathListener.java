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
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerTeleportEvent;

public class TournamentDeathListener implements Listener {

    private final CrankedTournaments astroTournamentsPlugin;
    private final TournamentManager tournamentManager;

    public TournamentDeathListener(CrankedTournaments astroTournamentsPlugin) {
        this.astroTournamentsPlugin = astroTournamentsPlugin;
        this.tournamentManager = astroTournamentsPlugin.getTournamentManager();
    }

    @EventHandler
    public void tournamentDeathListener(PlayerDeathEvent event) {
        if(event.getEntity() == null || event.getEntity().getKiller() == null) return;
        TournamentPlayer victim = tournamentManager.getTournamentPlayer(event.getEntity().getUniqueId());
        TournamentPlayer attacker;

        if(astroTournamentsPlugin.getTournamentManager().getTournamentMatchList().size() < 1) return;
        for (int i = 0; i < astroTournamentsPlugin.getTournamentManager().getTournamentMatchList().size(); i++) {


            TournamentMatch tournamentMatch = astroTournamentsPlugin.getTournamentManager().getTournamentMatchList().get(i);
            if(tournamentMatch.getPlayerOne() == victim || tournamentMatch.getPlayerTwo() == victim) {


                event.getDrops().clear();

                if(tournamentMatch.getPlayerOne() == victim) {
                    attacker = tournamentMatch.getPlayerTwo();
                } else {
                    victim = tournamentMatch.getPlayerTwo();
                    attacker = tournamentMatch.getPlayerOne();
                }

                for(TournamentPlayer player : astroTournamentsPlugin.getTournamentManager().getTournamentParticipants()) {
                    player.getPlayer().sendMessage(Utils.fixColor("&cTournaments &8| &7" + attacker.getPlayer().getName() + " &ehas beaten the player &7" + victim.getPlayer().getName() + " &ein a tournament match"));
                };


                tournamentMatch.getArena().reset();
                astroTournamentsPlugin.getTournamentManager().getTournamentMatchList().remove(tournamentMatch);

                if(astroTournamentsPlugin.getTournamentManager().getPlayerQueue().contains(tournamentManager.getTournamentPlayer(victim.getUuid()))) {
                    astroTournamentsPlugin.getTournamentManager().getPlayerQueue().removeFromQueue(victim);
                }
                astroTournamentsPlugin.getTournamentManager().getTournamentParticipants().remove(victim);
                victim.setInTournament(false);
                victim.getPlayer().sendMessage(Utils.fixColor("&cYou have been eliminated from the tournament"));

                attacker.getPlayer().teleport(astroTournamentsPlugin.getTournamentManager().getWaitingRoomLocation(), PlayerTeleportEvent.TeleportCause.UNKNOWN);

                if(astroTournamentsPlugin.getTournamentManager().getPlayerQueue().contains(attacker)) {
                    astroTournamentsPlugin.getTournamentManager().getPlayerQueue().removeFromQueue(attacker);
                }
                astroTournamentsPlugin.getTournamentManager().getPlayerQueue().enqueue(attacker);

                astroTournamentsPlugin.getServer().getScheduler().runTaskLater(astroTournamentsPlugin, () -> {
                    astroTournamentsPlugin.getTournamentManager().putNextPlayersInArenas();
                }, 20L);

                attacker.increaseKills();
                victim.increaseDeaths();
                victim.increaseLosses();


                victim.getPlayer().setHealth(victim.getPlayer().getMaxHealth());
                attacker.getPlayer().setHealth(attacker.getPlayer().getMaxHealth());
                attacker.getPlayer().setFireTicks(0);
                victim.getPlayer().setFireTicks(0);

                TournamentPlayer finalVictim = victim;
                TournamentPlayer finalAttacker = attacker;
                Bukkit.getScheduler().runTaskLater(astroTournamentsPlugin, ()-> {
                    InventoryUtils.clearInventory(finalVictim.getPlayer());
                    InventoryUtils.clearInventory(finalAttacker.getPlayer());
                }, 5L);


            }
        }
    }




}
