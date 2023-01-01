package net.crankedpvp.tournaments.struct;

import lombok.Getter;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.teams.struct.Team;
import net.crankedpvp.tournaments.TournamentsPlugin;
import net.crankedpvp.tournaments.TournamentsAPI;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerTeleportEvent;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Getter
public class TournamentTeam {

    private final TournamentPlayer leader;
    private final List<TournamentPlayer> members;

    public TournamentTeam(TournamentPlayer leader, List<TournamentPlayer> members) {
        this.leader = leader;
        this.members = members;
    }

    public TournamentTeam(Team team) {
        this.leader = new TournamentPlayer(team.getLeader().getUniqueId());
        List<TournamentPlayer> members = new ArrayList<>();
        for(Player member : team.getMembers()) {
            members.add(new TournamentPlayer(member.getUniqueId()));
        }
        this.members = members;
    }

    public int getTeamSize() {
        return this.getAllPlayers().size();
    }

    public List<TournamentPlayer> getAllPlayers() {
        List<TournamentPlayer> tempPlayers = new ArrayList<>();
        tempPlayers.add(this.leader);
        tempPlayers.addAll(this.members);
        return tempPlayers;
    }

    public List<Player> getAllPlayersAsPlayers() {
        return this.getAllPlayers().stream().map(TournamentPlayer::getPlayer).collect(Collectors.toList());
    }

    public void sendMessage(String message) {
        this.getAllPlayers().forEach(player -> player.sendMessage(CC.translate(message)));
    }

    public void playSound(Sound sound) {
        this.getAllPlayers().forEach(tournamentPlayer -> tournamentPlayer.getPlayer().playSound(tournamentPlayer.getPlayer().getLocation(), sound, 2.0f, 2.0f));
    }

    public void teleport(Location location) {
        this.getAllPlayers().forEach(tournamentPlayer -> tournamentPlayer.getPlayer().teleport(location, PlayerTeleportEvent.TeleportCause.UNKNOWN));
    }

    public void clearInventory() {
        this.getAllPlayers().forEach(tournamentPlayer -> TournamentsAPI.clearInventory(tournamentPlayer.getPlayer()));
    }

    public boolean hasPlayerAlive() {
        for(TournamentPlayer allPlayer : this.getAllPlayers()) {
            if(!allPlayer.isAlive()) return false;
        }
        return true;
    }

    public TournamentPlayer getTournamentPlayer(Player player) {
        for(TournamentPlayer tournamentPlayer : this.getAllPlayers()) {
            if(tournamentPlayer.getPlayerUUID().equals(player.getUniqueId())) return tournamentPlayer;
        }
        return null;
    }

    public boolean containsPlayer(TournamentPlayer tournamentPlayer) {
        return this.getAllPlayers().contains(tournamentPlayer);
    }

    public void win() {
        TournamentsPlugin.getInstance().getTournamentManager().getTeamQueue().enqueue(this);
        this.teleport(TournamentsPlugin.getInstance().getTournamentManager().getWaitingRoomLocation());
        this.clearInventory();
    }

    public void lose() {
        TournamentsPlugin.getInstance().getTournamentManager().getTournamentParticipants().remove(this);
        this.teleport(Bukkit.getWorld("world").getSpawnLocation());
        this.clearInventory();
    }


}
