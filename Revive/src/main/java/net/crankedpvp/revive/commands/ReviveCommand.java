package net.crankedpvp.revive.commands;

import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedutils.utils.Arrow;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.revive.CrankedRevivePlugin;
import net.crankedpvp.revive.data.ReviveUser;
import net.crankedpvp.revive.inventories.ReviveGUI;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Command("revive")
@Alias({"rev", "revives"})
public class ReviveCommand extends CommandBase {

    private CrankedRevivePlugin plugin;
    public ReviveCommand(CrankedRevivePlugin plugin) {
        this.plugin = plugin;
    }

    @Default
    @WrongUsage("/revive <name>")
    @Permission({"revive.command", "cranked.admin"})
    public void onReviveCommand(CommandSender sender, @Completion("#players") OfflinePlayer player) {
        Player pSender = (Player)sender;
        pSender.sendMessage(CC.translate("&d&lRevive &8" + Arrow.arrow() + " &7Revive data for &d" + player.getName() + " &7is being loaded..."));
        ReviveUser reviveUser = this.plugin.getReviveManager().getReviveUser(player.getUniqueId());
        long started = System.currentTimeMillis();
        pSender.sendMessage(CC.translate("&d&lRevive &8" + Arrow.arrow() + " &7Revive data for &d" + player.getName() + " &7was loaded in &d" + (System.currentTimeMillis() - started) + "ms"));
        ReviveGUI reviveGUI = new ReviveGUI(reviveUser);
        reviveGUI.getReviveGUI().open(pSender);
    }

    @SubCommand("logs")
    @Permission("cranked.admin")
    public void viewReviveLogsCommand(final CommandSender commandSender) {
        commandSender.sendMessage(CC.translate("&6Cranked &eRevive Logs"));
        for(String log : this.plugin.getAdminLogManager().getLogs()) {
            commandSender.sendMessage(CC.translate(" &f&l* " + log));
        }
    }

    @SubCommand("clearlogs")
    @Permission("cranked.admin")
    public void clearReviveLogsCommand(final CommandSender commandSender) {
        commandSender.sendMessage(CC.translate("&aCLEARED LOGS."));
        this.plugin.getAdminLogManager().clear();
    }
}
