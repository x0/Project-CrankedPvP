package net.crankedpvp.duels;

import com.google.common.collect.Maps;
import net.crankedpvp.crankedutils.utils.SoundUtils;
import net.crankedpvp.duels.struct.*;
import net.crankedpvp.teams.TeamsAPI;
import net.crankedpvp.teams.struct.Team;
import org.bukkit.Bukkit;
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
                .map(DuelsAPI::createDuelPlayer)
                .forEach(duelPlayerList::add);

        Player player = team.getLeader().getPlayer();
        return new DuelTeam(createDuelPlayer(player), duelPlayerList);
    }

    private static DuelPlayer createDuelPlayer(Player player) {
        return new DuelPlayer(player.getUniqueId(), false,
                player.getInventory().getContents(),
                player.getInventory().getHelmet(),
                player.getInventory().getChestplate(),
                player.getInventory().getLeggings(),
                player.getInventory().getBoots());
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
        for(DuelSetting value : DuelSetting.values()) {
            settings.put(value, false);
        }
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

    public static void eliminate(Player player) {
        player.getInventory().clear();
        player.getInventory().setHelmet(null);
        player.getInventory().setChestplate(null);
        player.getInventory().setLeggings(null);
        player.getInventory().setBoots(null);
        player.teleport(Bukkit.getWorld("world").getSpawnLocation());
        SoundUtils.tryPlayErrorSound(player);
        setPlayerDeadInDuel(player);
    }

}
