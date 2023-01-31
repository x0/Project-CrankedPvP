package net.crankedpvp.crankedcore.commands;

import me.mattstudios.mf.annotations.Alias;
import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Permission;
import me.mattstudios.mf.annotations.SubCommand;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedcore.CrankedCore;
import org.bukkit.command.CommandSender;

@Command("proxypatch")
public class ProxyPatchCommand extends CommandBase {

    private CrankedCore plugin;
    public ProxyPatchCommand(CrankedCore plugin) {
        this.plugin = plugin;
    }

    @SubCommand("end")
    @Alias({"cancel", "stop", "finish"})
    @Permission("cranked.admin")
    public void endCommand(final CommandSender commandSender) {
        this.plugin.getProxyPatchTask().end();
    }

    @SubCommand("start")
    @Permission("cranked.admin")
    public void startCommand(final CommandSender commandSender) {
        this.plugin.getProxyPatchTask().runTaskTimer(this.plugin, 200L, 20L);
    }

    @SubCommand("restart")
    @Permission("cranked.admin")
    public void restartCommand(final CommandSender commandSender) {
        this.plugin.getProxyPatchTask().end();
        this.plugin.getProxyPatchTask().runTaskTimer(this.plugin, 200L, 20L);
    }
}
