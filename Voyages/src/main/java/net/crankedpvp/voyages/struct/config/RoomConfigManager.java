package net.crankedpvp.voyages.struct.config;

import lombok.Getter;
import net.crankedpvp.voyages.VoyagePlugin;
import net.crankedpvp.voyages.struct.room.VoyageRoom;
import org.bukkit.configuration.file.FileConfiguration;

import java.util.HashMap;
import java.util.Map;

public class RoomConfigManager {

    @Getter
    private final Map<VoyageRoom<?>, RoomConfig> configs = new HashMap<>();

    public RoomConfigManager(VoyagePlugin plugin) {
        for (VoyageRoom<?> room : plugin.getVoyageRoomRegister().getVoyageRooms()) {
            RoomConfig roomConfig = new RoomConfig(plugin, "rooms/" + room.getID() + ".yml", room);
            configs.put(room, roomConfig);
        }
    }

    public void setupFiles() {
        configs.values().forEach(RoomConfig::setupConfigFile);
    }

    public void reloadFiles() {
        configs.values().forEach(RoomConfig::reloadConfig);
    }

    public RoomConfig getAbstractConfig(VoyageRoom<?> voyageRoom) {
        return configs.get(voyageRoom);
    }

    public FileConfiguration getConfig(VoyageRoom<?> voyageRoom) {
        return getAbstractConfig(voyageRoom).getConfig();
    }
}
