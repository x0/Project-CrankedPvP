package net.crankedpvp.voyages.rooms;

import net.crankedpvp.voyages.struct.player.VoyagePlayer;
import net.crankedpvp.voyages.struct.room.RoomOptions;
import net.crankedpvp.voyages.struct.room.VoyageRoom;
import org.bukkit.entity.Player;

public class TestRoom extends VoyageRoom<VoyagePlayer> {

    public TestRoom() {
        super("test", RoomOptions.builder().build());
    }

    @Override
    public void startVoyageRoom() {

    }

    @Override
    public void stopVoyageRoom() {

    }

    @Override
    public void joinVoyageRoom(Player player) {

    }

    @Override
    public void leaveVoyageRoom(Player player) {

    }
}
