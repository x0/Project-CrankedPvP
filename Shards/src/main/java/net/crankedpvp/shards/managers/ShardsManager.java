package net.crankedpvp.shards.managers;

import com.google.common.collect.ImmutableList;
import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.crankedutils.utils.EconomyUtils;
import net.crankedpvp.shards.ShardsPlugin;
import net.crankedpvp.shards.data.ShardsUser;
import net.crankedpvp.shards.struct.ShardTransaction;
import net.crankedpvp.storageutils.StorageUtils;
import net.crankedpvp.storageutils.utils.SaveLoadManager;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;

import java.util.List;
import java.util.Queue;
import java.util.UUID;
import java.util.concurrent.LinkedBlockingQueue;

@Getter
@Setter
public class ShardsManager extends SaveLoadManager<ShardsUser> {
    private long totalShards;
    private Queue<ShardTransaction> recentTransactions;
    private long value;
    public ShardsManager(ShardsPlugin plugin) {
        super(plugin, StorageUtils.getInstance().getGson(), "data/", ShardsUser.class);
        this.totalShards = 0;
        this.recentTransactions = new LinkedBlockingQueue<>(10);
    }

    public ShardsUser getShardsUser(UUID uuid) {
        if (!containsKey(uuid.toString())) {
            ShardsUser shardsUser = new ShardsUser(uuid);
            addToCache(shardsUser);
        }
        return getFromCache(uuid.toString());
    }

    public void onEnable() {
        loadAll();
        for (ShardsUser shardsUser : this.getCacheValues()) {
            totalShards += shardsUser.getBalance();
        }
    }

    public void addTransation(ShardTransaction shardTransaction) {
        boolean canOffer = this.recentTransactions.offer(shardTransaction);
        if (!canOffer) {
            this.recentTransactions.poll();
            this.recentTransactions.offer(shardTransaction);
        }
    }

    public List<ShardTransaction> getRecentTransactions() {
        return ImmutableList.copyOf(recentTransactions);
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
