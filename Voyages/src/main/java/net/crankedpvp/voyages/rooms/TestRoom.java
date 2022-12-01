package net.crankedpvp.voyages.rooms;

import net.crankedpvp.voyages.VoyagePlugin;
import net.crankedpvp.voyages.struct.annotations.ConfigValue;
import net.crankedpvp.voyages.struct.player.VoyagePlayer;
import net.crankedpvp.voyages.struct.room.RoomOptions;
import net.crankedpvp.voyages.struct.room.VoyageRoom;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;

import java.util.List;

public class TestRoom extends VoyageRoom<VoyagePlayer> {

    @ConfigValue
    private Location location = new Location(Bukkit.getWorld("world"), 0, 0,0);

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
    public void joinVoyageRoom(List<Player> participants) {

    }


    @Override
    public void kickFromVoyageRoom(Player player) {

    }
}
