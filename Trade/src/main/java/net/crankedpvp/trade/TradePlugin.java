package net.crankedpvp.trade;

import com.earth2me.essentials.Essentials;
import com.earth2me.essentials.User;
import com.google.common.collect.MapMaker;
import lombok.Getter;
import net.crankedpvp.crankedutils.utils.EssentialsUtils;
import net.crankedpvp.crankedutils.utils.PluginUtils;
import net.crankedpvp.trade.commands.TradeCommand;

import net.crankedpvp.trade.listeners.GUIListener;
import net.crankedpvp.trade.listeners.TradeListener;
import net.crankedpvp.trade.struct.PlayerTrade;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.scheduler.BukkitTask;

import java.util.Map;
import java.util.UUID;

public class TradePlugin extends JavaPlugin {

    @Getter
    private static TradePlugin instance;
    private final Map<UUID, PlayerTrade> playerTradeMap = (new MapMaker()).concurrencyLevel(32).makeMap();
    private BukkitTask tradeTask;
    private Essentials ess;

    @Override
    public void onEnable() {
        saveDefaultConfig();
        instance = this;
        this.ess = EssentialsUtils.getEssentials();


        PluginUtils.registerListeners(this, new TradeListener(this), new GUIListener());

        this.tradeTask = (new BukkitRunnable() {
            public void run() {
                playerTradeMap.values().forEach(PlayerTrade::onTradeTick);
            }
        }).runTaskTimer(this, 13L, 13L);

        getCommand("trade").setExecutor(new TradeCommand(instance));

    }

    @Override
    public void onDisable() {
        if (this.playerTradeMap.size() > 0) {
            Bukkit.getLogger().info("Cancelling " + this.playerTradeMap.values() + " player trades.");
            this.playerTradeMap.values().forEach((trade) -> {
                trade.cancelTrade((Player)null);
            });
        }

        if (this.tradeTask != null) {
            this.tradeTask.cancel();
        }
    }


    public PlayerTrade getCurrentTrade(Player player) {
        return this.playerTradeMap.get(player.getUniqueId());
    }

    public void unregisterTrade(PlayerTrade trade) {
        this.playerTradeMap.remove(trade.getPlayer1().getUniqueId());
        this.playerTradeMap.remove(trade.getPlayer2().getUniqueId());
    }

    public void startPlayerTrade(Player player, Player player2) {
        this.clearTeleportRequests(player);
        this.clearTeleportRequests(player2);
        player.closeInventory();
        player2.closeInventory();
        PlayerTrade trade = new PlayerTrade(player, player2);
        this.playerTradeMap.put(player.getUniqueId(), trade);
        this.playerTradeMap.put(player2.getUniqueId(), trade);
        trade.openTradeMenu();
        trade.playSound(Sound.WOOD_CLICK, 1.0F, 0.8F);
        player.sendMessage((String)(ChatColor.YELLOW + "Trading with " + ChatColor.BOLD + player2.getName() + ChatColor.YELLOW + "..."));
        player2.sendMessage((String)(ChatColor.YELLOW + "Trading with " + ChatColor.BOLD + player.getName() + ChatColor.YELLOW + "..."));
    }

    private void clearTeleportRequests(Player p) {
        if (this.ess != null) {
            try {
                User u = this.ess.getUser(p);
                if (u.getTeleportRequest() != null) {
                    u.requestTeleport(null, false);
                }
            } catch (Exception var3) {
                var3.printStackTrace();
            }
        }

    }

    public Map<UUID, PlayerTrade> getPlayerTradeMap() {
        return this.playerTradeMap;
    }


}