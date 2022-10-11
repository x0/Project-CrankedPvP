package net.crankedpvp.duels;

import com.google.common.collect.Maps;
import net.crankedpvp.duels.struct.*;
import net.crankedpvp.teams.TeamsAPI;
import net.crankedpvp.teams.struct.Team;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;

public class DuelsAPI {

    private static DuelManager duelManager = DuelsPlugin.getInstance().getDuelManager();

    private static DuelTeam createDuelTeamFromPlayer(Player sender) {
        Team team = TeamsAPI.hasTeam(sender) ? TeamsAPI.getTeamFromPlayer(sender) : TeamsAPI.createTeam(sender);
        List<DuelPlayer> duelPlayerList = new ArrayList<>();
        if(team.getMembers() != null && team.getMembers().size() > 0)
            team.getMembers().stream()
                .map(player -> new DuelPlayer(player.getUniqueId(), false))
                .forEach(duelPlayerList::add);
        return new DuelTeam(new DuelPlayer(team.getLeader().getUniqueId(), false), duelPlayerList);
    }

    public static DuelTeam getDuelTeamByPlayer(Player player) {
        for(DuelMatch duelMatch : duelManager.getDuelMatches()) {
            if(duelMatch.getTeamTwo().getDuelPlayersAsPlayers().contains(player)) return duelMatch.getTeamTwo();
            if(duelMatch.getTeamOne().getDuelPlayersAsPlayers().contains(player)) return duelMatch.getTeamOne();
        }
        return createDuelTeamFromPlayer(player);
    }

    public static DuelMatch getDuelMatchByPlayer(Player player) {
        return duelManager.getDuelMatchFromTeam(getDuelTeamByPlayer(player));
    }

    public static EnumMap<DuelSetting, Boolean> getDefaultSettings() {
        EnumMap<DuelSetting, Boolean> settings = Maps.newEnumMap(DuelSetting.class);
        settings.put(DuelSetting.RISK_INVENTORY, false);
        settings.put(DuelSetting.ENDER_PEARLS, true);
        settings.put(DuelSetting.GOLDEN_APPLES, true);
        settings.put(DuelSetting.DEATH_CERTIFICATES, true);
        settings.put(DuelSetting.POTIONS, true);
        return settings;
    }

    public static boolean isPlayerInDuel(Player player) {
        for(DuelMatch duelMatch : duelManager.getDuelMatches()) {
            if(duelMatch.getTeamTwo().getDuelPlayersAsPlayers().contains(player)) return true;
            if(duelMatch.getTeamOne().getDuelPlayersAsPlayers().contains(player)) return true;
        }
        return false;
    }

    public static void setPlayerDeadInDuel(Player player) {
        for(DuelMatch duelMatch : duelManager.getDuelMatches()) {
            if(duelMatch.getTeamTwo().getDuelPlayersAsPlayers().contains(player)) {
                for(DuelPlayer duelPlayersAsDuelPlayer : duelMatch.getTeamTwo().getDuelPlayersAsDuelPlayers()) {
                    if(!duelPlayersAsDuelPlayer.isDead() && duelPlayersAsDuelPlayer.getPlayerUUID() == player.getUniqueId()) {
                        duelPlayersAsDuelPlayer.setDead(true);}}}
            if(duelMatch.getTeamOne().getDuelPlayersAsPlayers().contains(player)) {
                for(DuelPlayer duelPlayersAsDuelPlayer : duelMatch.getTeamOne().getDuelPlayersAsDuelPlayers()) {
                    if(!duelPlayersAsDuelPlayer.isDead() && duelPlayersAsDuelPlayer.getPlayerUUID() == player.getUniqueId()) {
                        duelPlayersAsDuelPlayer.setDead(true);}}}
        }
    }
}
