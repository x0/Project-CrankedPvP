package net.crankedpvp.leaderboards;

import lombok.Getter;
import lombok.Setter;
import me.mattstudios.mf.base.CommandManager;
import net.crankedpvp.leaderboards.commands.LeaderboardCommand;
import net.crankedpvp.leaderboards.inventory.LeaderboardsInventory;
import net.crankedpvp.leaderboards.struct.LeaderboardRegister;
import net.crankedpvp.leaderboards.tasks.SynchroniseDataTask;
import org.bukkit.plugin.java.JavaPlugin;

public class LeaderboardsPlugin extends JavaPlugin {

    @Getter @Setter
    private LeaderboardsInventory leaderboardsInventory;

    @Getter
    private static LeaderboardsPlugin instance;

    private CommandManager commandManager;

    @Getter
    private LeaderboardRegister leaderboardRegister;

    @Override
    public void onEnable() {
        instance = this;

        this.commandManager = new CommandManager(this);
        this.commandManager.register(new LeaderboardCommand(this));
        this.leaderboardRegister = new LeaderboardRegister();
        this.leaderboardRegister.initialize();
        this.leaderboardsInventory = new LeaderboardsInventory();

        new SynchroniseDataTask().runTaskTimer(this, 0L, 300 * 20L);
    }
}
