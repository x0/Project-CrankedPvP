package net.crankedpvp.voyages.commands;

import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.InventoryUtils;
import net.crankedpvp.crankedutils.utils.serializer.location.LocationSerializerDeserializer;
import net.crankedpvp.voyages.VoyagePlugin;
import net.crankedpvp.voyages.struct.VoyageRoomRegister;
import net.crankedpvp.voyages.struct.config.RoomConfigManager;
import net.crankedpvp.voyages.struct.items.PortalSummoner;
import net.crankedpvp.voyages.struct.room.RoomID;
import net.crankedpvp.voyages.struct.room.VoyageRoom;
import org.bukkit.Location;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Command("voyage")
public class VoyageCommand extends CommandBase {

    private final VoyageRoomRegister voyageRoomRegister;
    private final RoomConfigManager roomConfigManager;

    public VoyageCommand(VoyagePlugin plugin) {
        this.voyageRoomRegister = plugin.getVoyageRoomRegister();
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
        for (VoyageRoom<?> voyageRoom : this.voyageRoomRegister.getVoyageRooms()) {
            commandSender.sendMessage(CC.translate("&aRoom Name: &f" + voyageRoom.getName() + " &8| &aSpawn Location: &f" + LocationSerializerDeserializer.serialize(voyageRoom.getSpawnLocation()).replace(":", " ")));
        }
    }

    @SubCommand("register")
    @Permission("cranked.admin")
    public void registerCommand(final Player sender, @Completion("#rooms") RoomID roomID) {
        Location location = sender.getLocation();

        Location spawnLocation = new Location(location.getWorld(), location.getBlockX(), location.getBlockY(), location.getBlockZ());

        VoyageRoom<?> voyageRoom = roomID.createNewRoom.apply(spawnLocation);
        this.voyageRoomRegister.register(voyageRoom);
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
