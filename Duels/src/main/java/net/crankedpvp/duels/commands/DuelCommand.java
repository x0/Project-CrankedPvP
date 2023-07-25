package net.crankedpvp.duels.commands;

import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.SoundUtils;
import net.crankedpvp.crankedutils.utils.WorldGuardUtils;
import net.crankedpvp.duels.DuelsAPI;
import net.crankedpvp.duels.DuelsPlugin;
import net.crankedpvp.duels.inventory.DuelAcceptUI;
import net.crankedpvp.duels.inventory.DuelSettingsUI;
import net.crankedpvp.duels.struct.*;
import org.bukkit.Sound;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Command("duel")
public class DuelCommand extends CommandBase {

    private final DuelsPlugin plugin;
    public DuelCommand(DuelsPlugin plugin) {
        this.plugin = plugin;
    }

    @Default
    public void defaultCommand(final CommandSender commandSender, @Optional @Completion("#players") final Player toDuel) {
        if(!(commandSender instanceof Player)) {
            commandSender.sendMessage(CC.translate("&cOnly players can execute this command"));
            return;
        }

        Player sender = ((Player) commandSender);

        if(toDuel == null) {
            sender.sendMessage(CC.translate("&cPlayer Duels"));
            sender.sendMessage(CC.translate("&f/duel <player>"));
            return;
        }

        if(!toDuel.isOnline()) {
            sender.sendMessage(CC.translate("&cThat player is not online"));
            SoundUtils.tryPlayErrorSound(sender);
            return;
        }

        if(this.plugin.getDuelManager().getDuelMatches().contains(DuelsAPI.getDuelMatchByPlayer(sender))) {
            DuelMatch duelMatch = DuelsAPI.getDuelMatchByPlayer(sender);
            if(duelMatch.getSendingTeam().getDuelPlayersAsPlayers().contains(sender)) {
                sender.sendMessage(CC.translate(DuelManager.prefix + "&cYou have already sent another team a duel request"));
                SoundUtils.tryPlayErrorSound(sender);
                return;
            }
            DuelsPlugin.getInstance().getDuelManager().getDuelMatches().remove(duelMatch);
            sender.sendMessage(CC.translate(DuelManager.prefix + "&cYour incoming duel request has been cancelled"));
        }

        if(WorldGuardUtils.canPvPInRegion(sender)) {
            sender.sendMessage(CC.translate(DuelManager.prefix + "&cYou cannot send a duel request unless you are in a safezone"));
            SoundUtils.tryPlayErrorSound(sender);
            return;
        }

        DuelTeam senderDuelTeam = DuelsAPI.getDuelTeamByPlayer(sender);
        DuelTeam receiverDuelTeam = DuelsAPI.getDuelTeamByPlayer(toDuel);
        if(senderDuelTeam.getAmountOfPlayers() != receiverDuelTeam.getAmountOfPlayers()) {
            sender.sendMessage(CC.translate(DuelManager.prefix + "&cYour team &7(" + senderDuelTeam.getAmountOfPlayers() + " players) &cdoes not have equal players to this team"));
            return;
        }

        DuelSettingsUI duelSettingsUI = new DuelSettingsUI(senderDuelTeam, receiverDuelTeam, DuelsAPI.getDefaultSettings());
        duelSettingsUI.getSettingsUI().open(sender);
    }


    @SubCommand("setspawn")
    @Permission("cranked.admin")
    public void setSpawnCommand(final Player player, String duelArenaName, String team) {
        if(this.plugin.getArenaRegister().containsKey(duelArenaName)) {
            DuelArena duelArena = this.plugin.getArenaRegister().getFromCache(duelArenaName);
            if(team.equals("true")) duelArena.setSpawnPointOne(player.getLocation());
            if(team.equals("false")) duelArena.setSpawnPointTwo(player.getLocation());
            return;
        }
        this.plugin.getArenaRegister().addToCache(new DuelArena(duelArenaName, player.getLocation(), player.getLocation()));

        player.sendMessage("setup");
        player.playSound(player.getLocation(), Sound.SUCCESSFUL_HIT, 2.0F, 2.0F);

    }

    @SubCommand("cancel")
    public void cancelCommand(final CommandSender commandSender) {
        if(!(commandSender instanceof Player)) {
            commandSender.sendMessage(CC.translate("&cOnly players can execute this command"));
            return;
        }

        Player sender = ((Player) commandSender);
        DuelTeam duelReceiver = DuelsAPI.getDuelTeamByPlayer(sender);
        if(!sender.getName().equals(duelReceiver.getDuelTeamLeader().getName())) {
            sender.sendMessage(CC.translate(DuelManager.prefix + "&cOnly the team leader can cancel duel requests"));
            return;
        }

        DuelMatch duelMatch = this.plugin.getDuelManager().getDuelMatchFromTeam(duelReceiver);
        this.plugin.getDuelManager().getDuelMatches().remove(duelMatch);
        for(Player allPlayer : duelMatch.getAllPlayers()) {
            allPlayer.sendMessage(CC.translate(DuelManager.prefix + "&cThis duel has been aborted by " + sender.getName()));
        }

    }


    @SubCommand("accept")
    public void acceptCommand(final CommandSender commandSender, @Completion("#players") final Player player) {
        if(!(commandSender instanceof Player)) {
            commandSender.sendMessage(CC.translate("&cOnly players can execute this command"));
            return;
        }

        Player sender = ((Player) commandSender);
        DuelTeam duelReceiver = DuelsAPI.getDuelTeamByPlayer(sender);
        if(!sender.getName().equals(duelReceiver.getDuelTeamLeader().getName())) {
            sender.sendMessage(CC.translate(DuelManager.prefix + "&cOnly the team leader can accept duel requests"));
            return;
        }

        if(!this.plugin.getDuelManager().hasBeenDueled(duelReceiver)) {
            sender.sendMessage(CC.translate(DuelManager.prefix + "&cYour team has not been sent a duel request"));
            return;
        }
        DuelTeam duelSender = DuelsAPI.getDuelTeamByPlayer(player);

        if(duelReceiver.getAmountOfPlayers() != duelSender.getAmountOfPlayers()) {
            sender.sendMessage(CC.translate(DuelManager.prefix + "&cYour team &7(" + duelReceiver.getAmountOfPlayers() + " players) &cdoes not have equal amount of players to this team"));
            return;
        }


        DuelMatch duelMatch = this.plugin.getDuelManager().getDuelMatchFromTeam(duelReceiver);
        if(WorldGuardUtils.canPvPInRegion(sender)) {
            sender.sendMessage(CC.translate(DuelManager.prefix + "&cYou cannot accept a duel request unless you are in a safezone"));
            SoundUtils.tryPlayErrorSound(sender);
            return;
        }

        for(Player duelMatchPlayer : duelMatch.getAllPlayers()) {
            if(WorldGuardUtils.canPvPInRegion(duelMatchPlayer)) {
                duelMatch.sendToAllPlayers(CC.translate(DuelManager.prefix + "&cThe duel cannot be accepted as &4" + duelMatchPlayer.getName() + " &cis not in a safezone"));
                SoundUtils.tryPlayErrorSound(sender);
                return;
            }
        }

        if(duelMatch.getDuelStatus() == DuelStatus.ACTIVE) {
            sender.sendMessage(DuelManager.prefix + "&cThis duel has already begun");
            sender.playSound(sender.getLocation(), Sound.ANVIL_BREAK, 2.0f, 2.0f);
            return;
        }
        //sender.sendMessage("YOUR TEAM (" + duelMatch.getTeamTwo().getAmountOfPlayers() + ") vs " + duelMatch.getTeamOne().getDuelTeamLeader().getName() + "'s Team (" + duelMatch.getTeamOne().getAmountOfPlayers() + ")");
        DuelAcceptUI duelAcceptUI = new DuelAcceptUI(duelMatch);
        duelAcceptUI.getAcceptUI().open(duelReceiver.getDuelTeamLeader());

    }
}
