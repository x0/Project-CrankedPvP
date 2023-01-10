package net.crankedpvp.events.game;

import lombok.Getter;
import net.crankedpvp.events.EventsPlugin;
import net.crankedpvp.events.game.games.ParkourMiniGame;
import net.crankedpvp.events.game.games.SumoMiniGame;
import org.bukkit.event.HandlerList;

import java.util.HashMap;
import java.util.Map;

public class MiniGameRegister {

    private final EventsPlugin plugin;
    @Getter
    private final Map<MiniGameType, MiniGame<?>> miniGames;

    public MiniGameRegister(EventsPlugin plugin) {
        this.plugin = plugin;
        this.miniGames = new HashMap<>();
    }

    public void initialize() {
        this.registerAll(new ParkourMiniGame(plugin), new SumoMiniGame(plugin));
    }

    private void registerAll(MiniGame<?>... miniGames) {
        for (MiniGame<?> miniGame : miniGames) {
            register(miniGame);
        }
    }

    private void register(MiniGame<?> miniGame) {
        try {
            this.miniGames.put(miniGame.getMiniGameType(), miniGame);

            plugin.getServer().getPluginManager().registerEvents(miniGame, plugin);

        } catch (Exception exception) {
            System.err.println("Failed to register minigame: " + miniGame.getMiniGameType().name());
        }
    }

    public void unregisterAll() {
        this.miniGames.forEach(((miniGameType, miniGame) -> {
            miniGame.stopMiniGame();
            HandlerList.unregisterAll(miniGame);
        }));
        this.miniGames.clear();
    }

    private void unregister(MiniGame<?> miniGame) {
        miniGame.stopMiniGame();
        HandlerList.unregisterAll(miniGame);
        this.miniGames.remove(miniGame.getMiniGameType());
    }

    public void reloadMiniGames() {
        this.unregisterAll();
        this.initialize();
    }

    public MiniGame<?> getMiniGame(MiniGameType miniGameType) {
        return this.miniGames.get(miniGameType);
    }
}
