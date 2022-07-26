package net.crankedpvp.spawners.data.ftop;

import com.massivecraft.factions.FPlayer;
import com.massivecraft.factions.Faction;
import net.crankedpvp.crankedutils.utils.EconomyUtils;
import net.crankedpvp.crankedutils.utils.FactionUtils;
import net.crankedpvp.spawners.SpawnerPlugin;
import net.crankedpvp.spawners.data.spawners.SpawnerData;
import net.crankedpvp.spawners.struct.ftop.FactionsTopManager;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.OfflinePlayer;

import java.util.Map;

public class FactionData {

    private final Faction faction;
    private final Object[] richestMember;
    private long memberValue;
    private long spawnerValue;
    private long spawnerAmount;
    private long stackedSpawners;

    public FactionData(Faction faction) {
        this.faction = faction;
        this.spawnerValue = 0L;
        this.memberValue = 0L;
        this.spawnerAmount = 0L;
        this.stackedSpawners = 0L;
        this.richestMember = new Object[2];
        double cash = 0.0D;
        String richest = "";
        for (FPlayer player : faction.getFPlayers()) {
            OfflinePlayer offlinePlayer = Bukkit.getOfflinePlayer(player.getName());
            if (offlinePlayer == null)
                continue;
            double balance = EconomyUtils.getBalance(offlinePlayer);
            if (balance > cash) {
                cash = balance;
                richest = offlinePlayer.getName();
            }
            this.memberValue = (long)(this.memberValue + balance);
        }
        this.richestMember[0] = richest;
        this.richestMember[1] = (long) cash;
        String tag = this.faction.getTag();
        for (Map.Entry<Location, SpawnerData> entry : SpawnerPlugin.getInstance().getSpawnersMap().entrySet()) {
            Location location = entry.getKey();
            SpawnerData spawnerData = entry.getValue();
            if (spawnerData == null) continue;
            if (FactionUtils.getFactionAt(location).getTag().contentEquals(tag)) {
                this.stackedSpawners++;
                this.spawnerAmount += spawnerData.getSpawnerAmount();
                this.spawnerValue += SpawnerPlugin.getInstance().getFactionsTopManager().getValueOfSpawner(spawnerData.getEntityType()) * spawnerData.getSpawnerAmount();
            }
        }
    }

    public long getSpawnerCount() {
        return this.spawnerAmount;
    }

    public long getSpawnerValue() {
        return this.spawnerValue;
    }

    public long getMemberValue() {
        return this.memberValue;
    }

    public long getStackedSpawnerCount() {
        return this.stackedSpawners;
    }

    public Faction getFaction() {
        return this.faction;
    }

    public String getRichestPlayer() {
        return (String)this.richestMember[0];
    }

    public long getRichestPlayerBalance() {
        return (Long) this.richestMember[1];
    }
}
