package net.crankedpvp.events.game;

import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.events.EventsPlugin;
import net.crankedpvp.events.game.tasks.AutoMiniGameTask;
import net.crankedpvp.events.utils.Utils;


@Getter
@Setter
public class MiniGameManager {

    private static final long TIME_BETWEEN_EVENTS_IN_SECS = 7200;

    private long lastMiniGameTime;
    private final MiniGameRegister miniGameRegister;
    private final EventsPlugin plugin;
    private AutoMiniGameTask autoMiniGameTask;
    private MiniGameType previousMiniGame;

    public MiniGameManager(EventsPlugin plugin) {
        this.miniGameRegister = plugin.getMiniGameRegister();
        this.previousMiniGame = MiniGameType.SUMO;
        this.plugin = plugin;
    }

    public void startAutoMiniGameTask() {
        this.autoMiniGameTask = new AutoMiniGameTask(this, this.miniGameRegister);
        this.autoMiniGameTask.runTaskTimer(plugin, TIME_BETWEEN_EVENTS_IN_SECS * 20, TIME_BETWEEN_EVENTS_IN_SECS * 20);
        this.lastMiniGameTime = System.currentTimeMillis();
    }

    public MiniGameType getNextMiniGame() {
        return previousMiniGame == MiniGameType.PARKOUR ? MiniGameType.SUMO : MiniGameType.PARKOUR;
    }

    public long getTimeInMsUntilNextMiniGame() {
        return (lastMiniGameTime + TIME_BETWEEN_EVENTS_IN_SECS * 1000) - System.currentTimeMillis();
    }

    public String getTimeUntilNextMiniGame() {
        return Utils.getSecondsAsString(this.getTimeInMsUntilNextMiniGame() / 1000);
    }
}
