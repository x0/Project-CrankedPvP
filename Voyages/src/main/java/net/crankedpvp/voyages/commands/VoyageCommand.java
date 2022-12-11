package net.crankedpvp.voyages.commands;

import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedutils.utils.InventoryUtils;
import net.crankedpvp.voyages.VoyagePlugin;
import net.crankedpvp.voyages.struct.VoyageRoomRegister;
import net.crankedpvp.voyages.struct.items.PortalSummoner;
import net.crankedpvp.voyages.struct.room.VoyageRoom;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Command("voyage")
public class VoyageCommand extends CommandBase {

    private final VoyagePlugin plugin;
    private final VoyageRoomRegister voyageRoomRegister;

    public VoyageCommand(VoyagePlugin plugin) {
        this.plugin = plugin;
        this.voyageRoomRegister = plugin.getVoyageRoomRegister();
    }

    @Default
    public void defaultCommand(final CommandSender commandSender) {

    }

    @SubCommand("reload")
    @Permission("cranked.admin")
    public void reloadCommand(final CommandSender commandSender) {

    }

    @SubCommand("giveup")
    @Alias("leave")
    @Permission("cranked.admin")
    public void leaveRoomCommand(final CommandSender commandSender) {

    }

    @SubCommand("stoproom")
    @Permission("cranked.admin")
    public void stopRoomCommand(final CommandSender commandSender, @Completion("#rooms") VoyageRoom<?> voyageRoom) {
        voyageRoom.stopVoyageRoom();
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
