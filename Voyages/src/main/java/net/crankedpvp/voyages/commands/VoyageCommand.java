package net.crankedpvp.voyages.commands;

import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedutils.utils.InventoryUtils;
import net.crankedpvp.voyages.VoyagePlugin;
import net.crankedpvp.voyages.struct.config.RoomConfigManager;
import net.crankedpvp.voyages.struct.items.PortalSummoner;
import net.crankedpvp.voyages.struct.room.Room;
import net.crankedpvp.voyages.struct.room.VoyageRoom;
import org.bukkit.Location;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Command("voyage")
public class VoyageCommand extends CommandBase {

    private final RoomConfigManager roomConfigManager;

    public VoyageCommand(VoyagePlugin plugin) {
        this.roomConfigManager = plugin.getRoomConfigManager();
    }

    @Default
    public void defaultCommand(final CommandSender commandSender) {

    }

    @SubCommand("reload")
    @Permission("cranked.admin")
    public void reloadCommand(final CommandSender commandSender) {

    }

    @SubCommand("rooms")
    @Permission("cranked.admin")
    public void roomsCommand(final CommandSender commandSender) {

    }

    @SubCommand("register")
    @Permission("cranked.admin")
    public void registerCommand(final Player sender, @Completion("#rooms") Room room) {
        Location location = sender.getLocation();

        Location spawnLocation = new Location(location.getWorld(), location.getBlockX(), location.getBlockY(), location.getBlockZ());

        VoyageRoom<?> voyageRoom = room.createNewRoom.apply(spawnLocation);
        this.roomConfigManager.addRoom(voyageRoom);
    }

    @SubCommand("giveup")
    @Alias("leave")
    @Permission("cranked.admin")
    public void leaveRoomCommand(final CommandSender commandSender) {

    }

    @SubCommand("summoner")
    @Permission("cranked.admin")
    public void summonerCommand(final CommandSender sender, @Optional Player player) {
        if (player != null) {
            player.getInventory().addItem(PortalSummoner.getItem());
            return;
        }

        if (sender instanceof Player) {
            InventoryUtils.giveItemToPlayer(((Player) sender), PortalSummoner.getItem());
        }
    }
}
