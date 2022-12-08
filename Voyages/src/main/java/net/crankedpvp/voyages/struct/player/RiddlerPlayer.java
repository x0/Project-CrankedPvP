package net.crankedpvp.voyages.struct.player;

import lombok.Getter;
import lombok.Setter;
import org.bukkit.entity.Player;

@Getter
@Setter
public class RiddlerPlayer extends VoyagePlayer {

    public String question;

    public RiddlerPlayer(Player player) {
        super(player);
    }

}
