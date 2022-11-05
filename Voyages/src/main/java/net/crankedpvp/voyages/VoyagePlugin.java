package net.crankedpvp.voyages;

import lombok.Getter;
import me.mattstudios.mf.base.CommandManager;
import me.mattstudios.mf.base.components.TypeResult;
import net.crankedpvp.voyages.commands.VoyageCommand;
import net.crankedpvp.voyages.struct.VoyageRoom;
import net.crankedpvp.voyages.struct.VoyageRoomRegister;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Arrays;
import java.util.stream.Collectors;

public class VoyagePlugin extends JavaPlugin {

    @Getter
    private static VoyagePlugin instance;

    @Getter
    private VoyageRoomRegister voyageRoomRegister;
    private CommandManager commandManager;

    @Override
    public void onEnable() {
        instance = this;
        this.commandManager = new CommandManager(this);
        this.registerCommandCompletion();
        this.registerCommandParameters();
        this.commandManager.register(new VoyageCommand(this));
        this.voyageRoomRegister = new VoyageRoomRegister(this);
        this.voyageRoomRegister.initialize();
    }

    @Override
    public void onDisable() {

    }

    private void registerCommandParameters() {
        this.commandManager.getParameterHandler().register(VoyageRoom.class, argument -> {
            VoyageRoom voyageRoom = this.voyageRoomRegister.getVoyageRoom(String.valueOf(argument));
            return new TypeResult(voyageRoom, argument);
        });
    }

    private void registerCommandCompletion() {
        this.commandManager.getCompletionHandler().register("#voyages", input -> this.voyageRoomRegister.getVoyageRooms().stream().map(VoyageRoom::getID).collect(Collectors.toList()));
        this.commandManager.getCompletionHandler().register("#boolean", input -> Arrays.asList("true", "false"));
    }

}
