package net.crankedpvp.voyages.commands;

import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Completion;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.annotations.SubCommand;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.voyages.VoyagePlugin;
import net.crankedpvp.voyages.struct.RoomStatus;
import net.crankedpvp.voyages.struct.VoyageRoom;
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

    @SubCommand("join")
    public void joinCommand(final Player player,  @Completion("#voyages") final VoyageRoom voyageRoom) {
        if(voyageRoom.getRoomStatus() != RoomStatus.STARTING) return;
        if(voyageRoom.tryJoinPlayer(player)) {
            player.sendMessage("joined");
        } else {
            player.sendMessage("full");
        }
    }

    @SubCommand("leave")
    public void leaveCommand(final Player player) {
        for(VoyageRoom voyageRoom : this.plugin.getVoyageRoomRegister().getVoyageRooms()) {
            if(!voyageRoom.isParticipant(player)) return;
            if(voyageRoom.tryLeavePlayer(player)) {
                player.sendMessage("left voyage room of ID: " + voyageRoom.getID());
                return;
            }
        }
    }

}
