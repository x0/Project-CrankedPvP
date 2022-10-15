package net.crankedpvp.duels.struct;

import lombok.AllArgsConstructor;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@AllArgsConstructor
public class DuelTeam {

    private DuelPlayer duelLeader;
    private List<DuelPlayer> duelTeamMembers;

    public List<DuelPlayer> getDuelPlayersAsDuelPlayers() {
        List<DuelPlayer> players = this.duelTeamMembers.size() > 0 ? new ArrayList<>(this.duelTeamMembers) : new ArrayList<>();
        players.add(duelLeader);
        return players;
    }

    public int getAmountOfPlayers() {
        return this.getDuelPlayersAsDuelPlayers().size();
    }

    public Player getDuelTeamLeader() {
        return Bukkit.getPlayer(this.duelLeader.getPlayerUUID());
    }

    public List<Player> getDuelPlayersAsPlayers() {
        return getDuelPlayersAsDuelPlayers().stream().map(duelPlayer -> Bukkit.getPlayer(duelPlayer.getPlayerUUID())).collect(Collectors.toList());
    }

    public List<UUID> getDuelPlayersAsPlayerUUIDs() {
        return getDuelPlayersAsDuelPlayers().stream().map(DuelPlayer::getPlayerUUID).collect(Collectors.toList());
    }

    public int getRemainingPlayersAmount() {
        return (int) getDuelPlayersAsDuelPlayers().stream().filter(duelPlayer -> !duelPlayer.isDead()).count();
    }

    public DuelPlayer getDuelPlayerFromPlayer(Player player) {
        for(DuelPlayer duelPlayer : getDuelPlayersAsDuelPlayers()) {
            if(duelPlayer.getPlayerUUID().equals(player.getUniqueId())) return duelPlayer;
        }
        return null;
    }
}
