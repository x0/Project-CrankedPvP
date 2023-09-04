package net.crankedpvp.events.commands;

import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.events.EventsPlugin;
import org.bukkit.entity.Player;

@Command("cerberus")
public class CerberusCommand extends CommandBase {

    private final EventsPlugin plugin;
    public CerberusCommand(EventsPlugin plugin) {
        this.plugin = plugin;
    }

    @Default
    public void defaultCommand(final Player player) {
        this.plugin.getCerberusInventory().getUI().open(player);
    }
}
