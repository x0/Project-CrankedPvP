package net.crankedpvp.leaderboards.commands;

import me.mattstudios.mf.annotations.Alias;
import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.leaderboards.LeaderboardsPlugin;
import net.crankedpvp.leaderboards.inventory.LeaderboardsInventory;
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
}
