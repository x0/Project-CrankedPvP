package net.crankedpvp.revive.commands;

import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.revive.CrankedRevivePlugin;
import net.crankedpvp.revive.data.ReviveUser;
import net.crankedpvp.revive.inventories.ReviveGUI;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Command("revive")
@Alias({"rev", "revives"})
public class ReviveCommand extends CommandBase {

    @Default
    @Permission({"revive.command", "cranked.admin"})
    public void onReviveCommand(CommandSender sender, @Optional @Completion("#players") OfflinePlayer player) {
        if(player == null) {
            sender.sendMessage("&c&l(!) &cUsage: /revive <player>");
            return;
        }
        Player pSender = (Player)sender;
        ReviveUser reviveUser = CrankedRevivePlugin.getInstance().getReviveManager().getReviveUser(player.getUniqueId());
            ReviveGUI reviveGUI = new ReviveGUI(reviveUser);
            reviveGUI.getReviveGUI().open(pSender);
    }

    @SubCommand("logs")
    @Permission("cranked.admin")
    public void viewReviveLogsCommand(final CommandSender commandSender) {

    }
}
