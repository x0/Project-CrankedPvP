package net.crankedpvp.duels.commands;

import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.SoundUtils;
import net.crankedpvp.duels.DuelsAPI;
import net.crankedpvp.duels.DuelsPlugin;
import net.crankedpvp.duels.inventory.DuelAcceptUI;
import net.crankedpvp.duels.inventory.DuelSettingsUI;
import net.crankedpvp.duels.struct.DuelManager;
import net.crankedpvp.duels.struct.DuelMatch;
import net.crankedpvp.duels.struct.DuelTeam;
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
            sender.sendMessage(CC.translate("&4Cranked Duels"));
            sender.sendMessage(CC.translate("&c/duel <player>"));
            return;
        }

        if(!toDuel.isOnline()) {
            sender.sendMessage(CC.translate("&cThat player is not online"));
            SoundUtils.tryPlayErrorSound(sender);
            return;
        }

        if(this.plugin.getDuelManager().getDuelMatches().contains(DuelsAPI.getDuelMatchByPlayer(sender))) {
            sender.sendMessage(CC.translate(DuelManager.prefix + "&cYou have already sent another team a duel request"));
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
        //sender.sendMessage("YOUR TEAM (" + duelMatch.getTeamTwo().getAmountOfPlayers() + ") vs " + duelMatch.getTeamOne().getDuelTeamLeader().getName() + "'s Team (" + duelMatch.getTeamOne().getAmountOfPlayers() + ")");
        DuelAcceptUI duelAcceptUI = new DuelAcceptUI(duelMatch);
        duelAcceptUI.getAcceptUI().open(duelReceiver.getDuelTeamLeader());

    }
}
