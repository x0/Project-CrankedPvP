package net.crankedpvp.shards.managers;

import com.google.common.collect.ImmutableList;
import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.crankedutils.utils.NumberUtils;
import net.crankedpvp.crankedutils.utils.PlayerUtils;
import net.crankedpvp.crankedutils.utils.StringUtils;
import net.crankedpvp.leaderboards.LeaderboardsAPI;
import net.crankedpvp.shards.ShardsPlugin;
import net.crankedpvp.shards.data.ShardsUser;
import net.crankedpvp.shards.events.PlayerShardBalanceUpdateEvent;
import net.crankedpvp.shards.language.Language;
import net.crankedpvp.shards.struct.ShardBalanceUpdateType;
import net.crankedpvp.shards.struct.ShardTransaction;
import net.crankedpvp.shards.utils.ConfigManager;
import net.crankedpvp.storageutils.StorageUtils;
import net.crankedpvp.storageutils.utils.SaveLoadManager;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.io.File;
import java.util.List;
import java.util.Queue;
import java.util.UUID;
import java.util.concurrent.LinkedBlockingQueue;

@Getter
@Setter
public class ShardsManager extends SaveLoadManager<ShardsUser> {

    private long totalShards;
    public Queue<ShardTransaction> recentTransactions;
    private long value;
    private ShardsShopManager shardsShopManager;
    private final ConfigManager configManager;

    public ShardsManager(ShardsPlugin plugin) {
        super(plugin, StorageUtils.getInstance().getGson(), "data/", ShardsUser.class);
        this.configManager = plugin.getConfigManager();
        this.totalShards = 0;
        this.recentTransactions = new LinkedBlockingQueue<>(10);
        this.shardsShopManager = ShardsPlugin.getInstance().getShardsShopManager();
    }

    public ShardsUser getShardsUser(UUID key) {
        if (!containsKey(key.toString())) {

            File file = new File(ShardsPlugin.getInstance().getDataFolder() + "/data/", key + ".json");
            if(!file.exists()) {
                Bukkit.getScheduler().runTaskAsynchronously(ShardsPlugin.getInstance(), () -> super.load(new File(ShardsPlugin.getInstance().getDataFolder() + "/data/", key + ".json")));
            }

            if (!containsKey(key.toString())) {
                addToCache(new ShardsUser(key));
            }
        }

        return getFromCache(key.toString());
    }

    /*
    public ShardsUser getShardsUser(UUID uuid) {
        if (!containsKey(uuid.toString())) {
            ShardsUser shardsUser = new ShardsUser(uuid);
            addToCache(shardsUser);
        }
        return getFromCache(uuid.toString());
    }

     */

    public void onEnable() {
        /*
        loadAll();
        for (ShardsUser shardsUser : this.getCacheValues()) {
            totalShards += shardsUser.getBalance();
        }
         */
        this.totalShards = 0;
    }

    public void purchaseItem(UUID uuid, ItemStack item, double price) {
        this.purchaseItem(Bukkit.getPlayer(uuid), item, price);
    }

    public void purchaseItem(Player player, ItemStack item, double price) {
        final UUID uuid = player.getUniqueId();
        ShardsUser shardsUser = getShardsUser(uuid);

        if (player.hasPermission("satan.discount")) {
            int discountPercent = this.configManager.getAbstractConfig(ConfigManager.ConfigFile.SETTINGS).getConfig().getInt("satan-discount");
            price = price - (price * discountPercent / 100);
        }

        if (shardsUser.canAfford(price)) {
            ShardTransaction shardTransaction = new ShardTransaction(shardsUser.getUuid(),price, System.currentTimeMillis(), item.getItemMeta().getDisplayName() == null ? item.getType().name() : item.getItemMeta().getDisplayName());
            shardsUser.addTransation(shardTransaction);
            shardsUser.removeShards(price);
            LeaderboardsAPI.getPlayerStats(uuid).addShardsSpent(price);
            PlayerShardBalanceUpdateEvent event = new PlayerShardBalanceUpdateEvent(shardsUser.getBalance(), (long) (shardsUser.getBalance() - price), ShardBalanceUpdateType.DECREASE);
            Bukkit.getServer().getPluginManager().callEvent(event);
            String message = Language.SUCCESSFUL_ITEM_PURCHASE.getMessage().replace("%price%", NumberUtils.formatMoney(price));
            message = message.replace("%itemName%", item.getItemMeta().getDisplayName() == null ? StringUtils.getProperCase(item.getType().name()) : item.getItemMeta().getDisplayName());
            Bukkit.getPlayer(uuid).sendMessage(message);
            PlayerUtils.giveOrDropProtectedItem(Bukkit.getPlayer(uuid), item, 60);
        } else {
            double missing = price - shardsUser.getBalance();
            String message = Language.NOT_ENOUGH_SHARDS.getMessage().replace("%missing%", NumberUtils.formatMoney(missing));
            message = message.replace("%itemName%", item.getItemMeta().getDisplayName() == null ? StringUtils.getProperCase(item.getType().name()) : item.getItemMeta().getDisplayName());
            Bukkit.getPlayer(uuid).sendMessage(message);
        }
    }


    public List<ShardTransaction> getRecentTransactionsList() {
        return ImmutableList.copyOf(recentTransactions).reverse();
    }

    public ShardsUser getRichestPlayer() {
        ShardsUser richest = getShardsUser(UUID.fromString("a86208fa-ecb2-4a3c-bed0-5136645e7d80"));
        long cash = 0;

        for (ShardsUser shardsUser : getCacheValues()) {

            long balance = shardsUser.getBalance();
            if (balance > cash) {
                cash = balance;
                richest = shardsUser;
            }
        }

        return richest;
    }


}
