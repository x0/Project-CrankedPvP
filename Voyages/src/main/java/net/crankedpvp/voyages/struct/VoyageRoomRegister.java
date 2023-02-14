package net.crankedpvp.voyages.struct;

import net.crankedpvp.voyages.VoyagePlugin;
import net.crankedpvp.voyages.struct.room.RoomID;
import net.crankedpvp.voyages.struct.room.VoyageRoom;
import org.bukkit.event.HandlerList;

import java.util.*;
import java.util.stream.Collectors;

public class VoyageRoomRegister {

    private final VoyagePlugin plugin;
    private final Map<RoomID, List<VoyageRoom<?>>> voyageRooms;

    public VoyageRoomRegister(VoyagePlugin plugin) {
        this.plugin = plugin;
        this.voyageRooms = new HashMap<>();
    }

    public void registerAll(VoyageRoom<?>... voyageRooms) {
        for (VoyageRoom<?> voyageRoom : voyageRooms) {
            register(voyageRoom);
        }
    }

    public void register(VoyageRoom<?> voyageRoom) {
        try {
            List<VoyageRoom<?>> rooms = this.getVoyageRooms(voyageRoom.getID());

            if (rooms == null) {
                rooms = new ArrayList<>();
            }

            rooms.add(voyageRoom);

            this.voyageRooms.put(voyageRoom.getID(), rooms);
            plugin.getServer().getPluginManager().registerEvents(voyageRoom, plugin);

        } catch (Exception exception) {
            System.err.println("Failed to register voyage room: " + voyageRoom.getName());
            exception.printStackTrace();
        }
    }

    public void unregisterAll() {
        this.voyageRooms.forEach((id, voyageRooms) -> {
            for (VoyageRoom<?> voyageRoom : voyageRooms) {
                HandlerList.unregisterAll();
                voyageRoom.stopVoyageRoom();
            }
        });
        this.voyageRooms.clear();
    }

    public void unregister(VoyageRoom<?> voyageRoom) {
        voyageRoom.stopVoyageRoom();
        HandlerList.unregisterAll(voyageRoom);
        this.voyageRooms.remove(voyageRoom.getID());
    }

    public List<VoyageRoom<?>> getVoyageRooms(RoomID roomID) {
        if(!this.voyageRooms.containsKey(roomID)) return null;
        return this.voyageRooms.get(roomID);
    }

    public Collection<VoyageRoom<?>> getVoyageRooms() {
        return this.voyageRooms.values().stream()
                .flatMap(List::stream)
                .collect(Collectors.toList());
    }
}
