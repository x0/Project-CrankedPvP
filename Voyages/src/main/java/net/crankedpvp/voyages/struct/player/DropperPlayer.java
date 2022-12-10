package net.crankedpvp.voyages.struct.player;

import lombok.Getter;
import lombok.Setter;
import org.bukkit.entity.Player;

public class DropperPlayer extends VoyagePlayer {

    @Getter @Setter
    public int deaths;

    public DropperPlayer(Player player) {
        super(player);
    }
}
