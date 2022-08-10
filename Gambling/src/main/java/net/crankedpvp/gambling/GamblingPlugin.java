package net.crankedpvp.gambling;

import com.earth2me.essentials.api.NoLoanPermittedException;
import com.earth2me.essentials.api.UserDoesNotExistException;
import lombok.Getter;
import net.crankedpvp.crankedutils.utils.EconomyUtils;
import net.crankedpvp.crankedutils.utils.PluginUtils;
import net.crankedpvp.gambling.coinflip.commands.CommandCoinFlip;
import net.crankedpvp.gambling.coinflip.listeners.InventoryListener;
import net.crankedpvp.gambling.coinflip.listeners.PlayerListener;
import net.crankedpvp.gambling.coinflip.struct.CoinFlipManager;
import net.crankedpvp.gambling.coinflip.struct.CoinFlipMatch;
import net.crankedpvp.gambling.data.GambleManager;
import net.crankedpvp.gambling.jackpot.commands.CommandJackpot;
import net.crankedpvp.gambling.jackpot.listeners.JackpotListener;
import net.crankedpvp.gambling.jackpot.struct.Jackpot;
import net.crankedpvp.gambling.jackpot.struct.JackpotManager;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.IOException;

@Getter
public class GamblingPlugin extends JavaPlugin {

    @Getter
    private static GamblingPlugin instance;

    private GambleManager gambleManager;
    private CoinFlipManager coinFlipManager;
    private JackpotManager jackpotManager;

    @Override
    public void onEnable() {
        instance = this;
        this.gambleManager = new GambleManager(this);
        this.coinFlipManager = new CoinFlipManager();
        this.jackpotManager = new JackpotManager();
        jackpotManager.startNewJackpot();
        gambleManager.loadAll();
        PluginUtils.registerListeners(this, new InventoryListener(), new PlayerListener(), new JackpotListener());
        getCommand("coinflip").setExecutor(new CommandCoinFlip());
        getCommand("jackpot").setExecutor(new CommandJackpot());

        this.getServer().getScheduler().scheduleAsyncRepeatingTask(this, () -> {
            this.jackpotManager.onJackpotTick();
        }, 20L, 20L);
        Bukkit.getScheduler().scheduleAsyncRepeatingTask(this, ()-> {
            System.out.println("[Gamble] Started auto saving stats");
            gambleManager.saveAll();
            System.out.println("[Gamble] Finished auto saving stats");

        }, 60L, 10*20*60);
    }

    @Override
    public void onDisable() {
        coinFlipManager.onDisable();
        gambleManager.saveAll();
        instance = null;

    }
}
