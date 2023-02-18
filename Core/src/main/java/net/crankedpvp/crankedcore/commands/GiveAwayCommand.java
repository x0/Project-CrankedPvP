package net.crankedpvp.crankedcore.commands;

import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedcore.CrankedCore;
import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Command("giveaway")
@Alias({"ga", "giveaways"})
public class GiveAwayCommand extends CommandBase {
    @Default
    public boolean onDefault(CommandSender sender) {
        Player player = (Player) sender;
        player.sendMessage(CC.translate(""));
        player.sendMessage(CC.translate("&b&lCranked Giveaways"));
        player.sendMessage(CC.translate("&b&l* &f/giveaway join &b- &7Join an active giveaway"));


        if (sender.hasPermission("cranked.giveaway")) {
            player.sendMessage(CC.translate("&b&l* &f/giveaway start <winners> <timeInS> &b- &7Start a giveaway"));
            player.sendMessage(CC.translate("&b&l* &f/giveaway cancel &b- &7Cancel a giveaway"));
        }
        player.sendMessage(CC.translate(""));
        return true;
    }

    @SubCommand("join")
    public void onCmdJoin(CommandSender sender) {
        CrankedCore.getInstance().getGiveAwayManager().joinGiveAway((Player) sender);
    }

    @SubCommand("start")
    @Permission("cranked.giveaway")
    public void onGaStart(CommandSender sender, Integer winners, Integer timeInS) {
        CrankedCore.getInstance().getGiveAwayManager().startGiveAway((Player) sender, winners, ((Player) sender).getItemInHand(), timeInS);

    }

    @SubCommand("cancel")
    @Permission("cranked.giveaway")
    public void onGaCancel(CommandSender sender) {
        CrankedCore.getInstance().getGiveAwayManager().cancelGiveAway((Player) sender);
    }

    @SubCommand("addfakejoins")
    @Permission("cranked.admin")
    public void addFakeJoinsCommand(final CommandSender commandSender, Integer amount) {
        CrankedCore.getInstance().getGiveAwayManager().addFakeJoins(amount);
    }


}

