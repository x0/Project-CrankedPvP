package net.crankedpvp.voyages.struct.player;

import lombok.Getter;
import lombok.Setter;
import org.bukkit.entity.Player;

@Getter
@Setter
public class TriviaPlayer extends VoyagePlayer {

    public String question;

    public TriviaPlayer(Player player) {
        super(player);
    }

}
