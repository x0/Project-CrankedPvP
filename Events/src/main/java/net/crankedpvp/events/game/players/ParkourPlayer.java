package net.crankedpvp.events.game.players;

import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.events.game.MiniGamePlayer;
import org.bukkit.entity.Player;

@Getter
public class ParkourPlayer extends MiniGamePlayer {

    @Setter
    private Byte currentCheckpoint;

    public ParkourPlayer(Player player) {
        super(player);
        this.currentCheckpoint = 0;
    }
}