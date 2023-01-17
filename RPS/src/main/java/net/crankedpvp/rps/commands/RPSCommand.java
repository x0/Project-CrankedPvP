package net.crankedpvp.rps.commands;

import net.crankedpvp.rps.RPSPlugin;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;

public class RPSCommand implements CommandExecutor {
    private final RPSPlugin core;

    public RPSCommand(RPSPlugin core) {
        this.core = core;
    }

    public boolean onCommand(CommandSender cs, Command cmd, String lb, String[] args) {
        if (args.length == 0) {
            this.core.getRpsUtilities().openRps(cs);
            return true;
        }
        if (args.length == 1) {
            if (args[0].equalsIgnoreCase("reload")) {
                this.core.getRpsUtilities().reloadFiles(cs);
            } else if (args[0].equalsIgnoreCase("cancel")) {
                this.core.getRpsUtilities().cancel(cs);
            } else if (args[0].equalsIgnoreCase("stats")) {
                this.core.getRpsUtilities().sendStats(cs, null);
            } else if (args[0].equalsIgnoreCase("toggle")) {
                this.core.getRpsUtilities().toggleNot(cs);
            } else {
                this.core.getRpsUtilities().sendHelp(cs);
            }
            return true;
        }
        if (args.length == 2) {
            if (args[0].equalsIgnoreCase("stats")) {
                this.core.getRpsUtilities().sendStats(cs, args[1]);
            } else if (args[0].equalsIgnoreCase("rig")) {
                this.core.getRpsUtilities().rig(cs, args[1]);
            } else if (args[0].equalsIgnoreCase("top")) {
                this.core.getRpsUtilities().topStats(cs, args[1]);
            } else {
                this.core.getRpsUtilities().createRps(cs, args[0], args[1]);
            }
            return true;
        }
        return true;
    }
}
