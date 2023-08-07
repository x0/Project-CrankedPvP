package net.crankedpvp.grindingsword.cache;

import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.NumberUtils;
import net.crankedpvp.crankedutils.utils.XPUtils;
import net.crankedpvp.cratekeys.CrankedCrateKeysAPI;
import net.crankedpvp.cratekeys.enums.CrateKeyType;
import net.crankedpvp.grindingsword.struct.GrindingSword;
import net.crankedpvp.leaderboards.LeaderboardsAPI;
import net.crankedpvp.shards.ShardsAPI;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;

@Getter
public class PlayerCache {

    private final Player player;
    private GrindingSword grindingSword;

    @Setter
    private long lastKilledInMs;


    private final Map<CrateKeyType, Integer> keys;
    private double shards;
    private double exp;
    private int mobsKilled;

    public PlayerCache(Player player) {
        this.player = player;
        this.grindingSword = null;
        this.keys = new HashMap<>();
        this.shards = 0;
        this.exp = 0;
        this.mobsKilled = 0;
        this.lastKilledInMs = System.currentTimeMillis();
    }

    public boolean hasBeenAmountOfTimeInSeconds(int seconds) {
        return System.currentTimeMillis() - this.lastKilledInMs > (seconds * 1000L);
    }

    public void setGrindingSword(GrindingSword grindingSword) {
        this.grindingSword = grindingSword;
    }

    public void addKey(CrateKeyType key) {
        if(keys.containsKey(key)) {
            int value = keys.get(key);
            keys.put(key, value + 1);
            return;
        }
        keys.put(key, 1);
    }

    public void addShards(double amount) {
        this.shards = this.shards + amount;
    }

    public void addMobsKilled(int amount) {
        this.mobsKilled = this.mobsKilled + amount;
    }

    public void addExp(double amount) {
        this.exp = this.exp + amount;
    }

    public int getAmountOfKeys() {
        int finalVal = 0;
        for(Integer value : this.keys.values()) {
            finalVal+=value;
        }
        return finalVal;
    }

    public void reset() {
        this.mobsKilled = 0;
        this.exp = 0;
        this.shards = 0;
        this.keys.clear();
    }

    public boolean areDefaultValues() {
        return this.exp == 0 && this.shards == 0 && this.keys.isEmpty();
    }

    public void giveRewardsToPlayer() {
        if(this.areDefaultValues()) return;
        this.keys.forEach((keyName, amount) -> CrankedCrateKeysAPI.givePlayerKeys(player, keyName, amount));
        XPUtils.addExperience(this.player, (int)this.exp);
        ShardsAPI.getShardsUser(this.player).addShards(this.shards);


        LeaderboardsAPI.getPlayerStats(player.getUniqueId()).addEXPGained((int) exp);
        LeaderboardsAPI.getPlayerStats(player.getUniqueId()).addMobsKilled(this.mobsKilled);

        player.sendMessage(CC.translate(""));
        player.sendMessage(CC.translate("&c&lGrinding Rewards"));
        player.sendMessage(CC.translate("&8 ➥ &7EXP: &e" + NumberUtils.formatMoney(exp)));
        player.sendMessage(CC.translate("&8 ➥ &7Shards: &b" + NumberUtils.formatMoney(shards) + "♦"));
        player.sendMessage(CC.translate("&8 ➥ &7Keys Gathered: &d" + NumberUtils.formatMoney(getAmountOfKeys())));
        player.sendMessage(CC.translate("&8 ➥ &7Mobs Killed: &c" + NumberUtils.formatMoney(mobsKilled)));
        player.sendMessage(CC.translate("&7&o(( Every &f15s &7&oyou will receive your grinding rewards from the last 15s. ))"));
        player.sendMessage(CC.translate(""));


        //player.sendMessage(CC.translate("&8 ➥ &7Money: &2$&a" + NumberUtils.formatMoney(moneyEarned)));
        this.reset();
    }
}
