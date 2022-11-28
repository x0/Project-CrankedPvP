package net.crankedpvp.voyages.commands;

import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Completion;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.annotations.SubCommand;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.voyages.VoyagePlugin;
import net.crankedpvp.voyages.struct.room.RoomStatus;
import net.crankedpvp.voyages.struct.room.VoyageRoom;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Command("voyage")
public class VoyageCommand extends CommandBase {

    private final VoyagePlugin plugin;
    public VoyageCommand(VoyagePlugin plugin) {
        this.plugin = plugin;
    }

    @Default
    public void defaultCommand(final CommandSender commandSender) {

    }

    @SubCommand("start")
    public void startCommand(final CommandSender commandSender, @Completion("#voyages") final String string) {
        VoyageRoom voyageRoom = this.plugin.getVoyageRoomRegister().getVoyageRoom(string);
        System.out.println(voyageRoom);
        System.out.println(voyageRoom.getID());
        voyageRoom.startCountdown();
        commandSender.sendMessage("started");
    }
}
