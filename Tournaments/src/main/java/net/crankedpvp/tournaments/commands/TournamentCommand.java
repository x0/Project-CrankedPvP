package net.crankedpvp.tournaments.commands;

import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.InventoryUtils;
import net.crankedpvp.crankedutils.utils.SoundUtils;
import net.crankedpvp.teams.TeamsAPI;
import net.crankedpvp.tournaments.CrankedTournaments;
import net.crankedpvp.tournaments.constants.TournamentStatus;
import net.crankedpvp.tournaments.struct.TournamentArena;
import net.crankedpvp.tournaments.struct.TournamentPlayer;
import net.crankedpvp.tournaments.struct.TournamentTeam;
import net.crankedpvp.tournaments.tasks.TournamentStartTask;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Command("tournament")
@Alias({"tm"})
public class TournamentCommand extends CommandBase {

    private TournamentStartTask tournamentStartTask;

    private CrankedTournaments plugin;
    public TournamentCommand(CrankedTournaments plugin) {
        this.plugin = plugin;
    }

    @Default
    public void defaultCommand(Player player) {

    }

    @SubCommand("start")
    @Permission("tournament.*")
    public void startTournamentCommand(CommandSender commandSender, @Optional Integer teamSize) {
        if(teamSize == null) teamSize = 1;

        if(plugin.getTournamentManager().isActive()) {
            commandSender.sendMessage(CC.translate("&cThere is already an active tournament event"));
            SoundUtils.tryPlayErrorSound(commandSender);
            return;
        }

        plugin.getTournamentManager().setTeamSize(teamSize);
        SoundUtils.playSoundIfPlayer(commandSender, Sound.ORB_PICKUP);
        plugin.getTournamentManager().setStatus(TournamentStatus.JOINABLE);
        this.tournamentStartTask = new TournamentStartTask(this.plugin);
        this.tournamentStartTask.runTaskTimer(this.plugin, 0L, 20L);
        commandSender.sendMessage(CC.translate("&aYou have successfully started a " + plugin.getTournamentManager().getTournamentTeamSizeFixedString() + " tournament"));
    }

    @SubCommand("forceend")
    @Permission("tournament.*")
    public void endTournamentCommand(CommandSender commandSender) {
        if(!plugin.getTournamentManager().isActive()) {
            commandSender.sendMessage(CC.translate("&cThere is not an active tournament event"));
            SoundUtils.tryPlayErrorSound(commandSender);
            return;
        }
        plugin.getTournamentManager().end();
        this.tournamentStartTask.cancel();
        commandSender.sendMessage(CC.translate("&aYou have successfully ended a tournament"));
        SoundUtils.playSoundIfPlayer(commandSender, Sound.BAT_TAKEOFF);
        Bukkit.broadcastMessage(CC.translate("&cThe ongoing tournament event has been forcefully ended"));
    }

    @SubCommand("join")
    public void joinTournamentCommand(Player player) {
        /*
        if(!plugin.getTournamentManager().isActive()) {
            player.sendMessage(CC.translate("&cThere is no tournament currently active"));
            player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
            return;
        }

         */
        if(!plugin.getTournamentManager().isJoinable()) {
            player.sendMessage(CC.translate("&cNo tournament is running or the tournament is no longer joinable"));
            player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
            return;
        }

        /*
        if(plugin.getTournamentManager().getTournamentParticipants().contains(player)) {
            player.sendMessage(CC.translate("&cYou are already in the tournament"));
            player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
            return;
        }

         */

        if(!InventoryUtils.isEmptyInventory(player)) {
            player.sendMessage(CC.translate("&cYou must have an empty inventory to join the tournament"));
            player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
            return;
        }

        if(plugin.getTournamentManager().getTeamSize() == 1) {
            if(TeamsAPI.hasTeam(player) && TeamsAPI.getTeamSize(player) > 1) {
                player.sendMessage(CC.translate("&cYou cannot have people in your team when joining a 1v1 tournament"));
                player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
                return;
            }
        }

        if(plugin.getTournamentManager().getTeamSize() > 1) {
            if(!runTeamChecks(player)) return;
        }


        if(!TeamsAPI.hasTeam(player)) {
            TeamsAPI.createTeam(player);
            return;
        }

        TournamentTeam tournamentTeam = new TournamentTeam(TeamsAPI.getTeamFromPlayer(player));
        this.finish(tournamentTeam);


    }

    private void finish(TournamentTeam tournamentTeam) {
        plugin.getTournamentManager().getTournamentParticipants().add(tournamentTeam);
        tournamentTeam.playSound(Sound.ORB_PICKUP);
        tournamentTeam.sendMessage("&aYou have successfully joined the tournament");
        tournamentTeam.teleport(this.plugin.getTournamentManager().getWaitingRoomLocation());
    }

    private boolean runTeamChecks(Player player) {

        if(!TeamsAPI.hasTeam(player)) {
            player.sendMessage(CC.translate("&cYou must have a team to join the tournament"));
            player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
            return false;
        }

        TournamentTeam tournamentTeam = new TournamentTeam(TeamsAPI.getTeamFromPlayer(player));

        if(plugin.getTournamentManager().getTournamentParticipants().contains(tournamentTeam)) {
            player.sendMessage(CC.translate("&cYour team is already in the tournament"));
            player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
            return false;
        }

        int maxPlayersInTeam = plugin.getTournamentManager().getTeamSize();
        if(tournamentTeam.getTeamSize() != maxPlayersInTeam) {
            player.sendMessage(CC.translate("&cYour team must only consist of " + maxPlayersInTeam + " players to join this tournament"));
            player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
            return false;
        }


        if(tournamentTeam.getLeader().getPlayer() != player) {
            player.sendMessage(CC.translate("&cYou must be the team leader to enter the tournament"));
            player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
            return false;
        }

        for(TournamentPlayer tournamentPlayer : tournamentTeam.getAllPlayers()) {
            if(!InventoryUtils.isEmptyInventory(tournamentPlayer.getPlayer())) {
                tournamentTeam.sendMessage("&c" + tournamentPlayer.getPlayer().getName() + " does not have an empty inventory");
                tournamentTeam.playSound(Sound.ANVIL_LAND);
                return false;
            }
        }

        this.finish(tournamentTeam);
        return true;
    }

    @SubCommand("setspawn")
    @Permission("cranked.admin")
    public void setSpawnCommand(final Player player, String tournamentArena, String team) {
        if(this.plugin.getArenaManager().containsKey(tournamentArena)) {
            TournamentArena tournamentArenaObject = this.plugin.getArenaManager().getFromCache(tournamentArena);
            if(team.equals("true")) tournamentArenaObject.setSpawnPointOne(player.getLocation());
            if(team.equals("false")) tournamentArenaObject.setSpawnPointTwo(player.getLocation());
            player.sendMessage("setup");
            return;
        }
        this.plugin.getArenaManager().addToCache(new TournamentArena(tournamentArena, player.getLocation(), player.getLocation(), false));

        player.sendMessage("setup");
        player.playSound(player.getLocation(), Sound.SUCCESSFUL_HIT, 2.0F, 2.0F);

    }
}
