package net.crankedpvp.help.commands;

import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.annotations.Permission;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.help.HelpPlugin;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Command("adminitems")
public class AdminItemsCommand extends CommandBase {

    private final HelpPlugin plugin;
    public AdminItemsCommand(HelpPlugin plugin) {
        this.plugin = plugin;
    }

    @Default
    @Permission("cranked.admin")
    public void defaultCommand(final CommandSender commandSender) {
        Player player = (Player) commandSender;
    }
}
