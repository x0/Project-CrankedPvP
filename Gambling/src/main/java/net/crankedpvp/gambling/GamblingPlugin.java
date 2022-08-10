package net.crankedpvp.gambling;

import lombok.Getter;
import net.crankedpvp.crankedutils.utils.CooldownUtils;
import net.crankedpvp.crankedutils.utils.EconomyUtils;
import net.crankedpvp.gambling.coinflip.commands.CommandCoinFlip;
import net.crankedpvp.gambling.coinflip.struct.CoinFlipManager;
import net.crankedpvp.gambling.coinflip.struct.CoinFlipMatch;
import net.crankedpvp.gambling.config.ConfigManager;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.IOException;

@Getter
public class GamblingPlugin extends JavaPlugin {

    @Getter
    private static GamblingPlugin instance;

    private ConfigManager configManager;
    private CoinFlipManager coinFlipManager;

    @Override
    public void onEnable() {
        instance = this;

        this.configManager = new ConfigManager(this);
        this.configManager.setupFiles();

        this.coinFlipManager = new CoinFlipManager();
        try {
            this.coinFlipManager.loadCoinFlips();
        } catch (IOException e) {
            e.printStackTrace();
        }
        this.coinFlipManager.loadToggles();

        getCommand("coinflip").setExecutor(new CommandCoinFlip());
    }

    @Override
    public void onDisable() {
        for (CoinFlipMatch active : this.coinFlipManager.getCoinFlipMatches()) {
            if (active.getMatchState() == CoinFlipMatch.MatchState.WAITING) {
                if (active.getStarterPlayer() == null) continue;
                EconomyUtils.depositBalance(active.getStarterPlayer(), active.getWager());
                Bukkit.getLogger().info("Depositing $" + active.getWager() + " to " + active.getStarterPlayer().getName() + " due to reload...");
                continue;
            }
            if (active.getMatchState() == CoinFlipMatch.MatchState.DONE) continue;
            if (active.getStarterPlayer() != null) {
                EconomyUtils.depositBalance(active.getStarterPlayer(), active.getWager());
                Bukkit.getLogger().info("Depositing $" + active.getWager() + " to " + active.getStarterPlayer().getName() + " due to reload...");
            }
            if (active.getSecondPlayer() == null) continue;
            EconomyUtils.depositBalance(active.getSecondPlayer(), active.getWager());
            Bukkit.getLogger().info("Depositing $" + active.getWager() + " to " + active.getSecondPlayer().getName() + " due to reload...");
        }
        this.coinFlipManager.getCoinFlipMatches().clear();
        try {
            this.coinFlipManager.saveCoinFlipRecords();
        } catch (IOException e) {
            e.printStackTrace();
        }
        this.coinFlipManager.saveToggles();
    }
}
