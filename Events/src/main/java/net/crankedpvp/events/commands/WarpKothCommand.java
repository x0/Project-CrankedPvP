package net.crankedpvp.events.commands;

import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.annotations.Permission;
import me.mattstudios.mf.annotations.SubCommand;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.events.EventsPlugin;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Command("warpkoth")
public class WarpKothCommand extends CommandBase {

    private final EventsPlugin plugin;
    public WarpKothCommand(EventsPlugin plugin) {
        this.plugin = plugin;
    }

    @Default
    public void defaultCommand(final Player player) {
        this.plugin.getWarpKothInventory().getUI().open(player);
    }

    @SubCommand("start")
    @Permission("events.start")
    public void startCommand(final CommandSender commandSender) {
        this.plugin.getWarpKothManager().startEvent();
    }
}
