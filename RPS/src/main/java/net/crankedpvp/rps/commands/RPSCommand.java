package net.crankedpvp.rps.commands;

import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.annotations.Optional;
import me.mattstudios.mf.annotations.SubCommand;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.rps.RPSPlugin;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Command("rps")
public class RPSCommand extends CommandBase {
    private final RPSPlugin core;

    public RPSCommand(RPSPlugin core) {
        this.core = core;
    }

    @Default
    public void openRps(CommandSender sender, @Optional String[] args) {
        if(args == null) {
            core.getRpsUtilities().openRps(sender);
            return;
        }

        if(args.length != 2) {
            core.getRpsUtilities().sendHelp(sender);
            return;
        }

        String money = args[0];
        String type = args[1];
        core.getRpsUtilities().createRps(sender, money, type);
    }

    @SubCommand("reload")
    public void reloadFiles(CommandSender sender) {
        core.getRpsUtilities().reloadFiles(sender);
    }

    @SubCommand("cancel")
    public void cancel(CommandSender sender) {
        core.getRpsUtilities().cancel(sender);
    }

    @SubCommand("stats")
    public void sendStats(CommandSender sender, @Optional String target) {
        if(target == null) target = sender.getName();
        core.getRpsUtilities().sendStats(sender, target);
    }

    @SubCommand("toggle")
    public void toggleNot(CommandSender sender) {
        core.getRpsUtilities().toggleNot(sender);
    }

    @SubCommand("rig")
    public void rig(CommandSender sender, @Optional Player player) {
        String target = player == null ? sender.getName() : player.getName();
        core.getRpsUtilities().rig(sender, target);
    }

    @SubCommand("top")
    public void topStats(CommandSender sender, String target) {
        core.getRpsUtilities().topStats(sender, target);
    }

    @SubCommand("create")
    public void createRps(CommandSender sender, String money, String type) {
        core.getRpsUtilities().createRps(sender, money, type);
    }
}