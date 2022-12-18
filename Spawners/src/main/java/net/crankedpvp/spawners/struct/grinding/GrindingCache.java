package net.crankedpvp.spawners.struct.grinding;

import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.EconomyUtils;
import net.crankedpvp.crankedutils.utils.NumberUtils;
import net.crankedpvp.crankedutils.utils.XPUtils;
import net.crankedpvp.leaderboards.LeaderboardsAPI;
import net.crankedpvp.shards.ShardsAPI;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.UUID;

public class GrindingCache {
    private int mobsKilled;
    private double moneyEarned;
    private int expEarned;
    private int shardsEarned;
    private UUID uuid;

    public GrindingCache(UUID uuid) {
        this.moneyEarned = 0;
        this.expEarned = 0;
        this.shardsEarned = 0;
        this.mobsKilled = 0;
        this.uuid = uuid;
    }

    public void claimGrindingRewards() {
        if (expEarned == 0 && moneyEarned == 0 && shardsEarned == 0) {
            return;
        }

        Player player = Bukkit.getPlayer(uuid);
        if (player == null || !player.isOnline()) return;

        XPUtils.addExperience(player, expEarned);
        EconomyUtils.depositBalance(player,moneyEarned);
        ShardsAPI.addShards(player, shardsEarned);
        LeaderboardsAPI.getPlayerStats(player.getUniqueId()).addEXPGained(expEarned);
        LeaderboardsAPI.getPlayerStats(player.getUniqueId()).addMobsKilled(this.mobsKilled);

        player.sendMessage(CC.translate(""));
        player.sendMessage(CC.translate("&6&lGrinding Rewards"));
        player.sendMessage(CC.translate("&8 ➥ &7EXP: &d" + NumberUtils.formatMoney(expEarned)));
        player.sendMessage(CC.translate("&8 ➥ &7Money: &2$&a" + NumberUtils.formatMoney(moneyEarned)));
        player.sendMessage(CC.translate("&8 ➥ &7Shards: &3♦&b" + NumberUtils.formatMoney(shardsEarned)));
        player.sendMessage(CC.translate("&8 ➥ &7Mobs Killed: &c" + NumberUtils.formatMoney(mobsKilled)));
        player.sendMessage(CC.translate("&7&o(( Every &f10s&7&o you will receive your grinding rewards from the last 10s. ))"));
        player.sendMessage(CC.translate(""));

        this.expEarned = 0;
        this.moneyEarned = 0;
        this.shardsEarned = 0;
        this.mobsKilled = 0;
    }

    public void addExp(int amount) {
        this.expEarned += amount;
    }

    public void addShards(int amount) {
        this.shardsEarned += amount;
    }

    public void addMoney(double amount) {
        this.moneyEarned += amount;
    }

    public void addMobKilled(int amount) {
        this.mobsKilled += amount;
    }

}
