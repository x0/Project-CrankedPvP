package net.crankedpvp.voyages.struct.rooms;

import net.crankedpvp.voyages.struct.RoomOptions;
import net.crankedpvp.voyages.struct.RoomStatus;
import net.crankedpvp.voyages.struct.RoomTier;
import net.crankedpvp.voyages.struct.VoyageRoom;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.HashMap;

public class TestRoom extends VoyageRoom {

    public TestRoom() {
        super("Test Room", Bukkit.getWorld("spawn").getSpawnLocation(), new HashMap<>(), RoomStatus.NOT_STARTED, RoomTier.ONE, RoomOptions.builder().build());
    }

    @Override
    public void startVoyageRoom() {

    }

    @Override
    public void stopVoyageRoom() {

    }

    @Override
    public void joinVoyageRoom(Player player) {
        player.teleport(this.getSpawnLocation());
        player.sendMessage("tp'd to spawn loc of room " + this.getID());
    }

    @Override
    public void leaveVoyageRoom(Player player) {

    }
}
