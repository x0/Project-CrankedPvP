package net.crankedpvp.leaderboards;

import com.gmail.filoghost.holographicdisplays.api.Hologram;
import com.gmail.filoghost.holographicdisplays.api.HologramsAPI;
import lombok.Getter;
import lombok.Setter;
import me.mattstudios.mf.base.CommandManager;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.leaderboards.commands.LeaderboardCommand;
import net.crankedpvp.leaderboards.inventory.LeaderboardsInventory;
import net.crankedpvp.leaderboards.listeners.PlayerDeathListener;
import net.crankedpvp.leaderboards.struct.LeaderboardRegister;
import net.crankedpvp.leaderboards.struct.PlayerStatsManager;
import net.crankedpvp.leaderboards.tasks.HologramUpdateTask;
import net.crankedpvp.leaderboards.tasks.UpdateLeaderboardInventoryTask;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

public class LeaderboardsPlugin extends JavaPlugin {

    @Getter @Setter
    private LeaderboardsInventory leaderboardsInventory;

    @Getter
    private static LeaderboardsPlugin instance;

    private CommandManager commandManager;

    @Getter
    private LeaderboardRegister leaderboardRegister;

    @Getter
    private PlayerStatsManager playerStatsManager;

    @Getter
    private Hologram hologram;

    @Override
    public void onEnable() {
        instance = this;

        this.commandManager = new CommandManager(this);
        this.commandManager.register(new LeaderboardCommand(this));
        this.leaderboardRegister = new LeaderboardRegister();
        this.leaderboardRegister.initialize();

        this.playerStatsManager = new PlayerStatsManager(this);
        this.playerStatsManager.loadAll();
        this.getServer().getScheduler().runTaskLater(this, () -> this.leaderboardsInventory = new LeaderboardsInventory(), 20L);

        this.registerListeners();
        this.hologram= HologramsAPI.createHologram(this, this.getLeaderboardRegister().getHologramLocation());
        for (int i = 0; i < 11; i++) {
            hologram.appendTextLine("{EMPTY}");
        }
        new HologramUpdateTask().runTaskTimer(this, 0L, 10*20);
        new UpdateLeaderboardInventoryTask().runTaskTimer(this, 0L, 300 * 20L);
    }

    private void registerListeners() {
        PluginManager pluginManager = this.getServer().getPluginManager();
        pluginManager.registerEvents(new PlayerDeathListener(this), this);
    }

    @Override
    public void onDisable() {
        this.playerStatsManager.saveAll();
        this.playerStatsManager = null;
    }
}
