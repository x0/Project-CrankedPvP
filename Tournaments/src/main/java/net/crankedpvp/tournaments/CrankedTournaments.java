package net.crankedpvp.tournaments;

import lombok.Getter;
import me.mattstudios.mf.base.CommandManager;
import net.crankedpvp.crankedutils.utils.Queue;
import net.crankedpvp.tournaments.commands.TournamentCommand;
import net.crankedpvp.tournaments.listeners.PlayerKickListener;
import net.crankedpvp.tournaments.listeners.PlayerQuitListener;
import net.crankedpvp.tournaments.listeners.TempFix;
import net.crankedpvp.tournaments.listeners.TournamentDeathListener;
import net.crankedpvp.tournaments.managers.TournamentManager;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

public class CrankedTournaments extends JavaPlugin {

    @Getter
    private static CrankedTournaments instance;

    @Getter
    private TournamentManager tournamentManager;

    @Getter
    private ArenaRegister arenaRegister;

    @Override
    public void onEnable() {

        instance = this;

        saveDefaultConfig();

        CommandManager commandManager = new CommandManager(this);
        commandManager.register(new TournamentCommand(this));

        this.tournamentManager = new TournamentManager(this);
        this.tournamentManager.setTeamQueue(new Queue<>());
        this.tournamentManager.setWaitingRoomLocation(getLocationFromString(this.getConfig().getString("Tournament.WaitingRoom.Location")));
        this.arenaRegister = new ArenaRegister(this);

        this.arenaRegister.registerArenas();

        this.registerListeners();

    }


    public void registerListeners() {
        PluginManager pluginManager = this.getServer().getPluginManager();
        pluginManager.registerEvents(new TournamentDeathListener(this), this);
        pluginManager.registerEvents(new PlayerQuitListener(this), this);
        pluginManager.registerEvents(new TempFix(this), this);
        pluginManager.registerEvents(new PlayerKickListener(this), this);
    }

    public Location getLocationFromString(String string) {
        String[] arg = string.split(",");
        double[] parsed = new double[3];
        for (int a = 0; a < 3; a++) {
            parsed[a] = Double.parseDouble(arg[a+1]);
        }

        return new Location(Bukkit.getWorld(arg[0]), parsed[0], parsed[1], parsed[2]);
    }
}
