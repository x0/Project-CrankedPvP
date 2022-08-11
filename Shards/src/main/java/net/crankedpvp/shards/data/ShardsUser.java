package net.crankedpvp.shards.data;

import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.shards.ShardsPlugin;
import net.crankedpvp.shards.struct.ShardTransaction;
import net.crankedpvp.storageutils.utils.KeyToSave;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
public class ShardsUser implements KeyToSave {
    private UUID uuid;
    private long balance;
    private long spent;
    private List<ShardTransaction> transactions;

    public ShardsUser(UUID uuid) {
        this.uuid = uuid;
        this.balance = 0;
        this.spent = 0;
        this.transactions = new ArrayList<>();
    }

    @Override
    public String getKey() {
        return uuid.toString();
    }

    @Override
    public void setKey(String s) {
        this.uuid = UUID.fromString(s);
    }

    public boolean canAfford(int price) {
        return balance >= price;
    }

    public void addShards(int amount) {
        ShardsPlugin.getInstance().getShardsManager().setTotalShards(ShardsPlugin.getInstance().getShardsManager().getTotalShards()+amount);
        balance+=amount;
    }

    public void removeShards(int amount) {
        ShardsPlugin.getInstance().getShardsManager().setTotalShards(ShardsPlugin.getInstance().getShardsManager().getTotalShards()-amount);
        spent+=amount;
        balance-=amount;
    }

    public void resetShards() {
        balance = 0;
    }

    public OfflinePlayer getOfflinePlayer() {
       return Bukkit.getOfflinePlayer(uuid);
    }
}
