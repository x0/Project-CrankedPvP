package net.crankedpvp.shards.data;

import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.shards.ShardsPlugin;
import net.crankedpvp.shards.ShardsPlugin;
import net.crankedpvp.shards.struct.ShardTransaction;
import net.crankedpvp.storageutils.utils.KeyToSave;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
public class ShardsUser implements KeyToSave {
    private UUID uuid;
    private Long balance;
    private Long spent;
    private List<ShardTransaction> transactions;
    private Long lastDailyRewardClaimed;

    public ShardsUser(UUID uuid) {
        this.uuid = uuid;
        this.balance = 0L;
        this.spent = 0L;
        this.transactions = new ArrayList<>();
        this.lastDailyRewardClaimed = 0L;
    }

    @Override
    public String getKey() {
        return uuid.toString();
    }

    @Override
    public void setKey(String s) {
        this.uuid = UUID.fromString(s);
    }

    public boolean canAfford(double price) {
        return balance >= price;
    }

    public boolean canRedeemDailyreward() {
        return System.currentTimeMillis() >= this.lastDailyRewardClaimed + 86400000;
    }

    public void addShards(double amount) {
        ShardsPlugin.getInstance().getShardsManager().setTotalShards((long) (ShardsPlugin.getInstance().getShardsManager().getTotalShards()+amount));
        balance+=(long)amount;
    }

    public void removeShards(double amount) {
        ShardsPlugin.getInstance().getShardsManager().setTotalShards((long) (ShardsPlugin.getInstance().getShardsManager().getTotalShards() -amount));
        spent+=(long)amount;
        balance-=(long)amount;
    }

    public void resetShards() {
        balance = 0L;
    }

    public void addTransation(ShardTransaction shardTransaction) {
        boolean canOffer = ShardsPlugin.getInstance().getShardsManager().getRecentTransactions().offer(shardTransaction);
        if (!canOffer) {
            ShardsPlugin.getInstance().getShardsManager().getRecentTransactions().poll();
            ShardsPlugin.getInstance().getShardsManager().getRecentTransactions().offer(shardTransaction);
        }
        transactions.add(shardTransaction);
    }

    public OfflinePlayer getOfflinePlayer() {
        return Bukkit.getOfflinePlayer(uuid);
    }
}
