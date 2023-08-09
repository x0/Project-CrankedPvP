package net.crankedpvp.leaderboards.commands;

import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.leaderboards.LeaderboardsAPI;
import net.crankedpvp.leaderboards.LeaderboardsPlugin;
import net.crankedpvp.leaderboards.inventory.LeaderboardsInventory;
import net.crankedpvp.leaderboards.struct.Leaderboard;
import net.crankedpvp.leaderboards.struct.PlayerStats;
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
    public void defaultCommand(Player sender, @Optional Player toFind) {
        if(toFind == null) {
            LeaderboardsInventory leaderboardsInventory = this.plugin.getLeaderboardsInventory();
            leaderboardsInventory.getUI().open(sender);
            return;
        }

        PlayerStats playerStats = this.plugin.getPlayerStatsManager().getPlayerStats(toFind.getUniqueId());
        for(String statString : playerStats.getAllStats()) {
            sender.sendMessage(statString);
        }
    }

    @SubCommand("sync")
    @Permission("cranked.admin")
    public void locationCommand(CommandSender commandSender) {
        long millis = System.currentTimeMillis();
        for(Leaderboard leaderboard : LeaderboardsPlugin.getInstance().getLeaderboardRegister().getLeaderboards()) {
            LeaderboardsAPI.updateLeaderboard(leaderboard);
        }
        LeaderboardsPlugin.getInstance().setLeaderboardsInventory(new LeaderboardsInventory());
        commandSender.sendMessage(CC.translate("&aLeaderboards synced in " + (System.currentTimeMillis() - millis) + "ms"));
    }

    @SubCommand("print")
    @Permission("cranked.admin")
    public void print(CommandSender commandSender, String leaderboardName) {
        Leaderboard leaderboard = this.plugin.getLeaderboardRegister().getLeaderboardFromID(leaderboardName);
        Bukkit.broadcastMessage("");
        Bukkit.broadcastMessage(CC.translate(leaderboard.getSecondaryColor() + leaderboard.getName() + " Leaderboard"));
        for(String string : LeaderboardsAPI.leaderboardListMap.get(leaderboard)) {
            Bukkit.broadcastMessage(CC.translate(string));
        }
    }
}
