package net.crankedpvp.voyages.struct;

import net.crankedpvp.voyages.VoyagePlugin;
import net.crankedpvp.voyages.rooms.MazeRoom;
import net.crankedpvp.voyages.rooms.RiddlerRoom;
import net.crankedpvp.voyages.rooms.TriviaRoom;
import net.crankedpvp.voyages.struct.room.VoyageRoom;
import org.bukkit.event.HandlerList;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class VoyageRoomRegister {

    private final VoyagePlugin plugin;
    private final Map<String, VoyageRoom<?>> voyageRooms;

    public VoyageRoomRegister(VoyagePlugin plugin) {
        this.plugin = plugin;
        this.voyageRooms = new HashMap<>();
    }

    public void initialize() {
        this.registerAll(new RiddlerRoom(), new MazeRoom(), new TriviaRoom());
    }

    private void registerAll(VoyageRoom<?>... voyageRooms) {
        for (VoyageRoom<?> voyageRoom : voyageRooms) {
            register(voyageRoom);
        }
    }

    private void register(VoyageRoom<?> voyageRoom) {
        try {
            this.voyageRooms.put(voyageRoom.getID(), voyageRoom);
            plugin.getServer().getPluginManager().registerEvents(voyageRoom, plugin);

        } catch (Exception exception) {
            System.err.println("Failed to register voyage room: " + voyageRoom.getName());
        }
    }

    public void unregisterAll() {
        this.voyageRooms.forEach((id, voyageRoom) -> {
            HandlerList.unregisterAll(voyageRoom);
            voyageRoom.stopVoyageRoom();
        });
        this.voyageRooms.clear();
    }

    private void unregister(VoyageRoom<?> voyageRoom) {
        voyageRoom.stopVoyageRoom();
        HandlerList.unregisterAll(voyageRoom);
        this.voyageRooms.remove(voyageRoom.getID());
    }

    public void reloadVoyageRooms() {
        this.unregisterAll();
        this.initialize();
    }

    public VoyageRoom<?> getVoyageRoom(String roomID) {
        if(!this.voyageRooms.containsKey(roomID)) return null;
        return this.voyageRooms.get(roomID);
    }

    public Collection<VoyageRoom<?>> getVoyageRooms() {
        return this.voyageRooms.values();
    }
}
