package net.crankedpvp.events.commands;

import me.mattstudios.mf.annotations.Alias;
import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.events.EventsPlugin;
import net.crankedpvp.events.inventories.MainEventsUI;
import org.bukkit.entity.Player;

@Command("event")
@Alias("events")
public class EventsCommand extends CommandBase {

    private final EventsPlugin plugin;

    public EventsCommand(EventsPlugin plugin) {
        this.plugin = plugin;
    }

    @Default
    public void baseCommand(Player sender) {
        MainEventsUI mainEventsUI = new MainEventsUI(plugin, sender);
        mainEventsUI.getEventsUI().open(sender);
    }

}
