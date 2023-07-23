package net.crankedpvp.duels.struct;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.function.Predicate;

@Getter @AllArgsConstructor
public class DuelMatch {

    private DuelTeam teamOne;
    private DuelTeam teamTwo;
    private EnumMap<DuelSetting, Boolean> settings;
    private DuelArena duelArena;

    @Setter
    private DuelStatus duelStatus;

    public DuelTeam getSendingTeam() {
        return this.teamOne;
    }

    public DuelTeam getReceivingTeam() {
        return this.teamTwo;
    }

    public List<DuelPlayer> getAllDuelPlayers() {
        List<DuelPlayer> players = new ArrayList<>();
        players.addAll(this.teamOne.getDuelPlayersAsDuelPlayers());
        players.addAll(this.teamTwo.getDuelPlayersAsDuelPlayers());
        return players;
    }

    public List<Player> getAllPlayers() {
        List<Player> players = new ArrayList<>();
        players.addAll(this.teamOne.getDuelPlayersAsPlayers());
        players.addAll(this.teamTwo.getDuelPlayersAsPlayers());
        return players;
    }

    public void sendToAllPlayers(String message) {
        this.getAllPlayers().forEach(player -> player.sendMessage(CC.translate(message)));
    }

    public boolean checkConditionOnMembers(Predicate<Player> condition) {
        for(Player player : this.getAllPlayers()) {
            if(!condition.test(player)) return false;
        }
        return true;
    }

}
