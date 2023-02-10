package net.crankedpvp.crankedcore.commands;

import me.mattstudios.mf.annotations.Alias;
import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Permission;
import me.mattstudios.mf.annotations.SubCommand;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedcore.CrankedCore;
import net.crankedpvp.crankedcore.tasks.ProxyPatchTask;
import org.bukkit.command.CommandSender;

@Command("proxypatch")
public class ProxyPatchCommand extends CommandBase {

    private CrankedCore plugin;
    public ProxyPatchCommand(CrankedCore plugin) {
        this.plugin = plugin;
    }

    @SubCommand("end")
    @Alias({"finish", "reset"})
    @Permission("cranked.admin")
    public void endCommand(final CommandSender commandSender) {
        this.plugin.getProxyPatchTask().end();
    }

    @SubCommand("start")
    @Permission("cranked.admin")
    public void startCommand(final CommandSender commandSender) {
        this.plugin.setProxyPatchTask(new ProxyPatchTask());
        this.plugin.getProxyPatchTask().runTaskTimer(this.plugin, 60L, 20L);
    }

    @SubCommand("restart")
    @Permission("cranked.admin")
    public void restartCommand(final CommandSender commandSender) {
        this.plugin.getProxyPatchTask().end();
        this.plugin.setProxyPatchTask(new ProxyPatchTask());
        this.plugin.getProxyPatchTask().runTaskTimer(this.plugin, 60L, 20L);
    }

    @SubCommand("stop")
    @Alias("cancel")
    @Permission("cranked.admin")
    public void stopCommand(final CommandSender commandSender) {
        this.plugin.getProxyPatchTask().cancel();
    }
}
