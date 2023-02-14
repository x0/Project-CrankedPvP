package net.crankedpvp.voyages.struct.config;

import lombok.Getter;
import net.crankedpvp.crankedutils.utils.serializer.location.LocationSerializerDeserializer;
import net.crankedpvp.voyages.VoyagePlugin;
import net.crankedpvp.voyages.struct.VoyageRoomRegister;
import net.crankedpvp.voyages.struct.room.RoomID;
import net.crankedpvp.voyages.struct.room.VoyageRoom;
import org.bukkit.configuration.file.FileConfiguration;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

public class RoomConfigManager {

    @Getter
    private final Map<VoyageRoom<?>, RoomConfig> configs = new HashMap<>();
    private final VoyagePlugin plugin;
    private final VoyageRoomRegister voyageRoomRegister;

    public RoomConfigManager(VoyagePlugin plugin) {
        this.plugin = plugin;
        this.voyageRoomRegister = plugin.getVoyageRoomRegister();
    }

    public void addRoom(VoyageRoom<?> room) {
        RoomConfig roomConfig = new RoomConfig(this.plugin, "rooms/" + room.getID().name().toLowerCase() + "/" + LocationSerializerDeserializer.serialize(room.getSpawnLocation()) + ".yml", room);
        this.configs.put(room, roomConfig);
        roomConfig.setupConfigFile();
    }

    public void loadRoomsFromFiles() {
        File dataFolder = new File(this.plugin.getDataFolder(), "rooms");
        File[] directoryListing = dataFolder.listFiles();
        if (directoryListing != null) {
            for (File child : directoryListing) {
                File[] roomFiles = child.listFiles();
                System.out.println(child.getName());
                if (roomFiles == null) continue;
                for (File roomFile : roomFiles) {
                    System.out.println(roomFile.getName());
                    String locationAsString = roomFile.getName().substring(0, roomFile.getName().length() - 4);
                    VoyageRoom<?> room = RoomID.valueOf(child.getName().toUpperCase()).createNewRoom.apply(LocationSerializerDeserializer.deserialize(locationAsString));
                    this.voyageRoomRegister.register(room);
                    this.addRoom(room);
                }
            }
        }
    }

    public void reloadFiles() {
        this.configs.values().forEach(RoomConfig::reloadConfig);
    }

    public RoomConfig getAbstractConfig(VoyageRoom<?> voyageRoom) {
        return this.configs.get(voyageRoom);
    }

    public FileConfiguration getConfig(VoyageRoom<?> voyageRoom) {
        return getAbstractConfig(voyageRoom).getConfig();
    }
}
