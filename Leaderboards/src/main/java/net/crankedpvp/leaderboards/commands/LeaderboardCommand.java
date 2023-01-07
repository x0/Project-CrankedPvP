package net.crankedpvp.leaderboards.commands;

import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.leaderboards.LeaderboardsAPI;
import net.crankedpvp.leaderboards.LeaderboardsPlugin;
import net.crankedpvp.leaderboards.inventory.LeaderboardsInventory;
import net.crankedpvp.leaderboards.struct.Leaderboard;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Command("leaderboard")
@Alias("leaderboards")
public class LeaderboardCommand extends CommandBase {

    private final LeaderboardsPlugin plugin;
    public LeaderboardCommand(LeaderboardsPlugin plugin) {
        this.plugin = plugin;
    }

    @Default
    public void defaultCommand(Player player) {
        LeaderboardsInventory leaderboardsInventory = this.plugin.getLeaderboardsInventory();
        leaderboardsInventory.getUI().open(player);
    }

    @SubCommand("sync")
    @Permission("cranked.admin")
    public void syncCommand(CommandSender commandSender) {
        long millis = System.currentTimeMillis();
        LeaderboardsPlugin.getInstance().setLeaderboardsInventory(new LeaderboardsInventory());
        commandSender.sendMessage(CC.translate("&aLeaderboards synced in " + (System.currentTimeMillis() - millis) + "ms"));
    }

    @SubCommand("sync")
    @Permission("cranked.admin")
    public void locationCommand(CommandSender commandSender) {
        long millis = System.currentTimeMillis();
        LeaderboardsPlugin.getInstance().setLeaderboardsInventory(new LeaderboardsInventory());
        commandSender.sendMessage(CC.translate("&aLeaderboards synced in " + (System.currentTimeMillis() - millis) + "ms"));
    }

    @SubCommand("print")
    @Permission("cranked.admin")
    public void print(CommandSender commandSender, String leaderboardName) {
        Leaderboard leaderboard = this.plugin.getLeaderboardRegister().getLeaderboardFromID(leaderboardName);
        for(String string : LeaderboardsAPI.topPlayersInLeaderBoard(leaderboard)) {
            Bukkit.broadcastMessage(CC.translate(string));
        }
    }
}
