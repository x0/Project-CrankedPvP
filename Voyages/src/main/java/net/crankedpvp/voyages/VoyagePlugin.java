package net.crankedpvp.voyages;

import lombok.AccessLevel;
import lombok.Getter;
import me.mattstudios.mf.base.CommandManager;
import me.mattstudios.mf.base.components.TypeResult;
import net.crankedpvp.crankedutils.utils.PluginUtils;
import net.crankedpvp.voyages.commands.VoyageCommand;
import net.crankedpvp.voyages.listeners.PortalListeners;
import net.crankedpvp.voyages.struct.VoyageRoomRegister;
import net.crankedpvp.voyages.struct.config.ConfigManager;
import net.crankedpvp.voyages.struct.config.RoomConfig;
import net.crankedpvp.voyages.struct.config.RoomConfigManager;
import net.crankedpvp.voyages.struct.room.VoyageRoom;
import net.crankedpvp.voyages.struct.voyage.Voyage;
import net.crankedpvp.voyages.struct.voyage.VoyageLootManager;
import net.crankedpvp.voyages.struct.voyage.VoyageManager;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Arrays;
import java.util.stream.Collectors;

@Getter

public class VoyagePlugin extends JavaPlugin {

    @Getter
    private static VoyagePlugin instance;

    @Getter(AccessLevel.PRIVATE)
    private CommandManager commandManager;
    private VoyageRoomRegister voyageRoomRegister;
    private VoyageManager voyageManager;
    private RoomConfigManager roomConfigManager;
    private ConfigManager configManager;
    private VoyageLootManager voyageLootManager;

    @Override
    public void onEnable() {
        instance = this;

        this.commandManager = new CommandManager(this);
        this.registerCommandCompletion();
        this.registerCommandParameters();
        this.commandManager.register(new VoyageCommand(this));


        this.voyageRoomRegister = new VoyageRoomRegister(this);
        this.voyageRoomRegister.initialize();

        this.voyageManager = new VoyageManager(this);

        this.roomConfigManager = new RoomConfigManager(this);
        this.roomConfigManager.setupFiles();

        this.configManager = new ConfigManager(this);
        this.configManager.setupFiles();

        this.voyageLootManager = new VoyageLootManager(this);

        PluginUtils.registerListeners(this, new PortalListeners(this));
    }

    @Override
    public void onDisable() {
        for (Voyage activeVoyage : this.voyageManager.getActiveVoyages()) {
            activeVoyage.getPortal().delete();
        }
    }

    private void registerCommandParameters() {
        this.commandManager.getParameterHandler().register(VoyageRoom.class, argument -> {
            VoyageRoom<?> voyageRoom = this.voyageRoomRegister.getVoyageRoom(String.valueOf(argument));
            return new TypeResult(voyageRoom, argument);
        });
    }

    private void registerCommandCompletion() {
        this.commandManager.getCompletionHandler().register("#rooms", input -> this.voyageRoomRegister.getVoyageRooms().stream().map(VoyageRoom::getID).collect(Collectors.toList()));
        this.commandManager.getCompletionHandler().register("#boolean", input -> Arrays.asList("true", "false"));
    }
}
