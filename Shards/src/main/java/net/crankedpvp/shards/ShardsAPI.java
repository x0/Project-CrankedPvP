package net.crankedpvp.shards;

import net.crankedpvp.shards.data.ShardsUser;
import net.crankedpvp.shards.managers.ShardsManager;
import org.bukkit.entity.Player;

public class ShardsAPI {
    private static final ShardsPlugin plugin = ShardsPlugin.getInstance();
    private static final ShardsManager shardsManager = plugin.getShardsManager();

    public static void addShards(Player player, double amount) {
        shardsManager.getShardsUser(player.getUniqueId()).addShards((long) amount);
    }

    public static void removeShards(Player player, double amount) {
        shardsManager.getShardsUser(player.getUniqueId()).removeShards((long) amount);
    }

    public static void resetShards(Player player) {
        shardsManager.getShardsUser(player.getUniqueId()).resetShards();
    }

    public static double getBalance(Player player) {
        return shardsManager.getShardsUser(player.getUniqueId()).getBalance();
    }

    public static ShardsUser getShardsUser(Player player) {
        return shardsManager.getShardsUser(player.getUniqueId());
    }
}
