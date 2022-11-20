package net.crankedpvp.tournaments.commands;

import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.InventoryUtils;
import net.crankedpvp.teams.TeamsAPI;
import net.crankedpvp.tournaments.CrankedTournaments;
import net.crankedpvp.tournaments.TournamentsAPI;
import net.crankedpvp.tournaments.inventory.TournamentInventory;
import net.crankedpvp.tournaments.tasks.TournamentStartTask;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffectType;

import java.util.concurrent.atomic.AtomicBoolean;

@Command("tournament")
@Alias({"tm", "crankedtournament", "tournaments"})
public class TournamentCommand extends CommandBase {

    private TournamentStartTask tournamentStartTask;

    private final CrankedTournaments plugin;
    public TournamentCommand(CrankedTournaments plugin) {
        this.plugin = plugin;
    }

    @Default
    public void defaultCommand(CommandSender commandSender) {
        Player player = (Player)commandSender;
        TournamentInventory tournamentInventory = new TournamentInventory(plugin, player);
        tournamentInventory.getUI().open(player);
        player.playSound(player.getLocation(), Sound.CHEST_OPEN, 2.0F, 2.0F);
    }

    @SubCommand("help")
    public void helpCommand(CommandSender commandSender) {
        if(commandSender.hasPermission("tournament.*")) {
            sendAdminHelp(commandSender);
            return;
        }
        sendUserHelp(commandSender);
    }

    @SubCommand("join")
    public void joinCommand(CommandSender commandSender) {
        Player player = (Player)commandSender;
        if(!plugin.getTournamentManager().isActive()) {
            player.sendMessage(CC.translate("&cThere is no tournament currently active"));
            player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
            return;
        }
        if(!plugin.getTournamentManager().isJoinable()) {
            player.sendMessage(CC.translate("&cYou can no longer join this tournament"));
            player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
            return;
        }
        if(plugin.getTournamentManager().getTournamentParticipants().contains(player)) {
            player.sendMessage(CC.translate("&cYou are already in the tournament"));
            player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
            return;
        }

        if(!InventoryUtils.isEmptyInventory(player)) {
            player.sendMessage(CC.translate("&cYou must have an empty inventory to join the tournament"));
            player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
            return;
        }

        if(plugin.getTournamentManager().getTournamentTeamSize() == 1) {
            if(TeamsAPI.hasTeam(player) && TeamsAPI.getTeamSize(player) > 1) {
                player.sendMessage(CC.translate("&cYou cannot have people in your team when joining a 1v1 tournament"));
                player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
                return;
            }
        }

        if(plugin.getTournamentManager().getTournamentTeamSize() != 1) {

            if(!TeamsAPI.hasTeam(player)) {
                player.sendMessage(CC.translate("&cYou must have a team to join the tournament"));
                player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
                return;
            }

            if(plugin.getTournamentManager().getTeamParticipants().contains(TeamsAPI.getTeamFromPlayer(player))) {
                player.sendMessage(CC.translate("&cYour team is already in the tournament"));
                player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
                return;
            }

            int maxPlayersInTeam = plugin.getTournamentManager().getTournamentTeamSize();
            if(TeamsAPI.getTeamSize(player) != maxPlayersInTeam) {
                player.sendMessage(CC.translate("&cYour team must only consist of " + maxPlayersInTeam + " players to join this tournament"));
                player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
                return;
            }


            if(TeamsAPI.getTeamLeader(player) != player) {
                player.sendMessage(CC.translate("&cYou must be the team leader to enter the tournament"));
                player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
                return;
            }

            AtomicBoolean test = new AtomicBoolean(false);
            TeamsAPI.getAllPlayersInTeam(player).forEach(teamPlayer -> {
                if(!InventoryUtils.isEmptyInventory(teamPlayer)) {
                    teamPlayer.sendMessage(CC.translate("&cYou must have an empty inventory to join the tournament"));
                    teamPlayer.playSound(teamPlayer.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
                    player.sendMessage(CC.translate("&eThe player &7" + teamPlayer.getName() + " &edoes not have an empty inventory"));
                    test.set(true);
                }
            });
            if(test.get()) return;

            TeamsAPI.getTeamFromPlayer(player).getMembers().forEach(teamPlayer -> {
                plugin.getTournamentManager().getTournamentParticipants().add(teamPlayer);
                teamPlayer.playSound(teamPlayer.getLocation(), Sound.ORB_PICKUP, 2.0F, 2.0F);
                teamPlayer.teleport(plugin.getTournamentManager().getWaitingRoomLocation());
                teamPlayer.sendMessage(CC.translate("&aYou have successfully joined the tournament"));
            });
        }

        plugin.getTournamentManager().getTournamentParticipants().add(player);
        player.playSound(player.getLocation(), Sound.ORB_PICKUP, 2.0F, 2.0F);
        player.teleport(plugin.getTournamentManager().getWaitingRoomLocation());
        player.sendMessage(CC.translate("&aYou have successfully joined the tournament"));
        if(!TeamsAPI.hasTeam(player)) {
            plugin.getTournamentManager().getTeamParticipants().add(TournamentsAPI.createTournamentTeam(player));
            return;
        }
        plugin.getTournamentManager().getTeamParticipants().add(TournamentsAPI.getTournamentTeamFromPlayer(player));
    }

    @SubCommand("leave")
    public void leaveCommand(CommandSender commandSender) {
        Player player = (Player) commandSender;
        if(!plugin.getTournamentManager().isActive()) {
            player.sendMessage(CC.translate("&cThere is no tournament currently active"));
            player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
            return;
        }
        if(!plugin.getTournamentManager().getTournamentParticipants().contains(player)) {
            player.sendMessage(CC.translate("&cYou are not in the tournament"));
            player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
            return;
        }

        if(plugin.getTournamentManager().getTournamentTeamSize() != 1) {
            if(!TeamsAPI.hasTeam(player)) {
                System.out.println("ERROR: PLAYER IS IN TOURNAMENT WITH NO TEAM");
                return;
            }
            if(TeamsAPI.getTeamSize(player) != plugin.getTournamentManager().getTournamentTeamSize()) {
                System.out.println("ERROR: PLAYER's TEAM HAS AN UNEXPECTED AMOUNT OF PLAYERS");
                return;
            }

            TeamsAPI.getTeamFromPlayer(player).getMembers().forEach(teamPlayer -> {
                plugin.getTournamentManager().getTournamentParticipants().remove(teamPlayer);
                teamPlayer.playSound(teamPlayer.getLocation(), Sound.CHICKEN_EGG_POP, 2.0F, 2.0F);
                teamPlayer.teleport(plugin.getLocationFromString(plugin.getConfig().getString("Spawn")));
                teamPlayer.sendMessage(CC.translate("&aYou have successfully left the tournament"));
            });
            player = TeamsAPI.getTeamLeader(player);
        }

        plugin.getTournamentManager().getTournamentParticipants().remove(player);
        plugin.getTournamentManager().getTeamQueue().removeFromQueue(TournamentsAPI.getTournamentTeamFromPlayer(player));
        player.playSound(player.getLocation(), Sound.CHICKEN_EGG_POP, 2.0F, 2.0F);
        player.teleport(plugin.getLocationFromString(plugin.getConfig().getString("Spawn")));
        player.sendMessage(CC.translate("&aYou have successfully left the tournament"));
    }

    @SubCommand("info")
    public void infoCommand(CommandSender commandSender) {
        Player player = (Player) commandSender;
        if(!plugin.getTournamentManager().isActive()) {
            player.sendMessage(CC.translate("&cThere is no tournament currently active"));
            player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
            return;
        }
        player.sendMessage("");
        player.sendMessage(CC.translate("&c&lCranked&f&lPvP &8| &cTournaments"));
        player.sendMessage(CC.translate("&fPlayers Remaining: &c" + plugin.getTournamentManager().getTournamentParticipants().size()));
        player.sendMessage(CC.translate("&fTournament Type: &c" + plugin.getTournamentManager().getTournamentTeamSizeFixedString()));
        player.sendMessage("");
    }

    @SubCommand("start")
    @Permission("tournaments.*")
    @NoPermission("&cAn internal error occurred when executing this command.")
    public void startCommand(CommandSender commandSender, @Optional Integer teamSize) {
        Player player = (Player) commandSender;
        if(teamSize == null) teamSize = 1;

        if(plugin.getTournamentManager().isActive()) {
            player.sendMessage(CC.translate("&cThere is already an active tournament event"));
            player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
            return;
        }



        plugin.getTournamentManager().setTournamentTeamSize(teamSize);
        player.playSound(player.getLocation(), Sound.ORB_PICKUP, 2.0F, 2.0F);
        plugin.getTournamentManager().setActive(true);
        plugin.getTournamentManager().setJoinable(true);
        this.tournamentStartTask = new TournamentStartTask(plugin);
        player.sendMessage(CC.translate("&aYou have successfully started a " + plugin.getTournamentManager().getTournamentTeamSizeFixedString() + " tournament"));
    }



    @SubCommand("end")
    @Permission("tournaments.*")
    @NoPermission("&cAn internal error occurred when executing this command.")
    public void endCommand(CommandSender commandSender) {
        Player player = (Player) commandSender;
        if(!plugin.getTournamentManager().isActive()) {
            player.sendMessage(CC.translate("&cThere is not an active tournament event"));
            player.playSound(player.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
            return;
        }
        plugin.getTournamentManager().getTournamentParticipants().forEach(tournamentPlayer -> {
            emptyInventory(tournamentPlayer);
            tournamentPlayer.teleport(plugin.getLocationFromString(plugin.getConfig().getString("Spawn")));
        });
        this.tournamentStartTask.cancel();
        plugin.getTournamentManager().getTournamentParticipants().clear();
        plugin.getTournamentManager().getTeamQueue().clear();
        player.sendMessage(CC.translate("&aYou have successfully ended a tournament"));
        player.playSound(player.getLocation(), Sound.BAT_TAKEOFF, 2.0F, 2.0F);
        plugin.getTournamentManager().setActive(false);
        plugin.getTournamentManager().setJoinable(false);
        Bukkit.broadcastMessage(CC.translate("&cThe ongoing tournament event has been forcefully ended"));
    }

    private void emptyInventory(Player player) {
        player.getInventory().clear();
        player.getInventory().setHelmet(null);
        player.getInventory().setChestplate(null);
        player.getInventory().setLeggings(null);
        player.getInventory().setBoots(null);
        player.removePotionEffect(PotionEffectType.SPEED);
    }

    private void sendUserHelp(CommandSender commandSender) {
        commandSender.sendMessage(CC.translate("&a-------[ &2Tournaments &a]-------"));
        commandSender.sendMessage(CC.translate("&a[] &8- &7Optional argument"));
        commandSender.sendMessage(CC.translate("&2<> &8- &7Required argument"));
        commandSender.sendMessage("");
        commandSender.sendMessage(CC.translate(" &2* &a/tournament join"));
        commandSender.sendMessage(CC.translate(" &2* &a/tournament leave"));
        commandSender.sendMessage(CC.translate(" &2* &a/tournament info"));
        commandSender.sendMessage(CC.translate("&a-------[ &2Tournaments  &a]-------"));
    }

    private void sendAdminHelp(CommandSender commandSender) {
        commandSender.sendMessage(CC.translate("&a-------[ &2Tournaments &a]-------"));
        commandSender.sendMessage(CC.translate("&a[] &8- &7Optional argument"));
        commandSender.sendMessage(CC.translate("&2<> &8- &7Required argument"));
        commandSender.sendMessage("");
        commandSender.sendMessage(CC.translate(" &2* &a/tournament join"));
        commandSender.sendMessage(CC.translate(" &2* &a/tournament leave"));
        commandSender.sendMessage(CC.translate(" &2* &a/tournament info"));
        commandSender.sendMessage("");
        commandSender.sendMessage(CC.translate(" &2* &a/tournament start <type>"));
        commandSender.sendMessage(CC.translate(" &2* &a/tournament end"));
        commandSender.sendMessage(CC.translate(" &2* &a/tournament reload"));
        commandSender.sendMessage(CC.translate("&a-------[ &2Tournaments  &a]-------"));
    }

}
