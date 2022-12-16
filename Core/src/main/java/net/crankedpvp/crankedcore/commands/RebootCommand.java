package net.crankedpvp.crankedcore.commands;

import net.crankedpvp.crankedutils.utils.CC;
import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedcore.CrankedCore;
import net.crankedpvp.crankedcore.language.Language;
import net.crankedpvp.crankedcore.struct.reboot.Reboot;
import org.bukkit.command.CommandSender;

@Command("reboot")
@Alias({"creboot", "shutdown"})
public class RebootCommand extends CommandBase {

    private final CrankedCore plugin;

    public RebootCommand(CrankedCore plugin) {
        this.plugin = plugin;
    }

    @Default
    @Permission("cranked.admin")
    public void onCommand(CommandSender sender) {
        sender.sendMessage(CC.translate("&cUsage: /reboot <start/cancel>"));
    }

    @SubCommand("cancel")
    @WrongUsage("&cUsage: /reboot cancel")
    public void cancel(CommandSender sender) {
        if (plugin.getReboot() == null) {
            Language.REBOOT_NOT_SCHEDULED.send(sender);
        } else {
            plugin.getReboot().cancel();
            plugin.setReboot(null);
            Language.REBOOT_CANCEL.send(sender);
        }
    }

    @SubCommand("start")
    @WrongUsage("&cUsage: /reboot start <seconds>")
    public void start(CommandSender sender, Integer seconds) {
        if (plugin.getReboot() == null) {
            plugin.setReboot(new Reboot(seconds));
            plugin.getReboot().runTaskTimer(plugin, 20L, 20L);
        } else {
            plugin.getReboot().setSecondsUntilShutdown(seconds);
        }
        Language.REBOOT_SCHEDULED.send(sender, str -> str.replace("%time%", String.valueOf(seconds)));
    }
}
