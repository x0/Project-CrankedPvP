package net.crankedpvp.tournaments;

import net.crankedpvp.crankedenchants.CrankedEnchantsAPI;
import net.crankedpvp.tournaments.managers.TournamentManager;
import net.crankedpvp.tournaments.struct.TournamentMatch;
import net.crankedpvp.tournaments.struct.TournamentPlayer;
import net.crankedpvp.tournaments.struct.TournamentTeam;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class TournamentsAPI {

    private static TournamentManager tournamentManager = TournamentsPlugin.getInstance().getTournamentManager();

    public static void clearInventory(Player player) {
        player.getInventory().clear();
        player.getInventory().setArmorContents(new ItemStack[4]);
        player.getActivePotionEffects().clear();
        CrankedEnchantsAPI.clearEnchantsFromCache(player);
    }

    public static TournamentTeam getTournamentTeamFromPlayer(Player player) {
        for(TournamentTeam tournamentTeam : tournamentManager.getTournamentParticipants()) {
            for(TournamentPlayer tournamentPlayer : tournamentTeam.getAllPlayers()) {
                if(tournamentPlayer.getPlayerUUID().equals(player.getUniqueId())) return tournamentTeam;
            }
        }
        return null;
    }


    public static boolean isPlayerInTournament(Player player) {
        for(TournamentTeam tournamentTeam : tournamentManager.getTournamentParticipants()) {
            if(tournamentTeam.getAllPlayersAsPlayers().contains(player)) return true;
        }
        return false;
    }

    public static TournamentMatch findTournamentMatchFromPlayer(TournamentPlayer tournamentPlayer) {
        for(TournamentMatch tournamentMatch : tournamentManager.getTournamentMatchList()) {
            if(tournamentMatch.getTeamOne().containsPlayer(tournamentPlayer)) return tournamentMatch;
            if(tournamentMatch.getTeamTwo().containsPlayer(tournamentPlayer)) return tournamentMatch;
        }
        return null;
    }


}
