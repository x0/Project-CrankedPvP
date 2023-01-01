package net.crankedpvp.tournaments.struct;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.bukkit.event.player.PlayerTeleportEvent;

@Getter @AllArgsConstructor
public class TournamentMatch {

    private TournamentTeam teamOne;
    private TournamentTeam teamTwo;
    private TournamentArena arena;

    public void start() {

        for(TournamentPlayer tournamentPlayer : this.teamOne.getAllPlayers()) {
            tournamentPlayer.getPlayer().teleport(this.arena.getSpawnPointOne(), PlayerTeleportEvent.TeleportCause.UNKNOWN);
            tournamentPlayer.sendMessage("good luck");
        }

        for(TournamentPlayer tournamentPlayer : this.teamTwo.getAllPlayers()) {
            tournamentPlayer.getPlayer().teleport(this.arena.getSpawnPointTwo(), PlayerTeleportEvent.TeleportCause.UNKNOWN);
            tournamentPlayer.sendMessage("good luck");
        }
    }

}
