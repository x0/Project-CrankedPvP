package net.crankedpvp.events.commands;

import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.events.EventsPlugin;
import org.bukkit.entity.Player;

@Command("citadel")
public class CitadelCommand extends CommandBase {

    private final EventsPlugin plugin;
    public CitadelCommand(EventsPlugin plugin) {
        this.plugin = plugin;
    }

    @Default
    public void defaultCommand(final Player player) {
        this.plugin.getCitadelInventory().getUI().open(player);
    }
}
