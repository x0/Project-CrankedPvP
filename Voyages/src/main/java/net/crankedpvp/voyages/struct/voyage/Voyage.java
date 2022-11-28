package net.crankedpvp.voyages.struct.voyage;

import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;

public class Voyage {

    private final List<Player> participants;

    public Voyage() {
        this.participants = new ArrayList<>(8);
    }

    private void addParticipant(Player player) {
        if (this.participants.size() == 8) return;
        this.participants.add(player);
    }

    private boolean isVoyageFull() {
        return this.participants.size() >= 8;
    }
}
