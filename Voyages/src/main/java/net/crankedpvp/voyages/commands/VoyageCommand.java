package net.crankedpvp.voyages.commands;

import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedutils.utils.InventoryUtils;
import net.crankedpvp.voyages.VoyagePlugin;
import net.crankedpvp.voyages.struct.items.PortalSummoner;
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

    @SubCommand("reload")
    @Permission("cranked.admin")
    public void reloadCommand(final CommandSender commandSender) {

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
