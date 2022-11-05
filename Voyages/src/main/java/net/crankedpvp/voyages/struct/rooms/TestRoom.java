package net.crankedpvp.voyages.struct.rooms;

import net.crankedpvp.voyages.struct.RoomOptions;
import net.crankedpvp.voyages.struct.RoomStatus;
import net.crankedpvp.voyages.struct.RoomTier;
import net.crankedpvp.voyages.struct.VoyageRoom;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.HashMap;

public class TestRoom extends VoyageRoom {

    public TestRoom() {
        super("Test", new Location(Bukkit.getWorld("VoyageWorld"), 12.5, 15.5, -44.5), new HashMap<>(), RoomStatus.NOT_STARTED, RoomTier.ONE, RoomOptions.builder().build());
    }

    @Override
    public void startVoyageRoom() {
        super.getVoyagePlayers().forEach(((uuid, voyagePlayer) -> {
            voyagePlayer.sendMessage("&cComplete the parkour");
            voyagePlayer.getPlayer().addPotionEffect(new PotionEffect(PotionEffectType.SPEED, Integer.MAX_VALUE, 0, false, false));

        }));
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
