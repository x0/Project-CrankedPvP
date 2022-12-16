package net.crankedpvp.crankedcore.commands;

import net.crankedpvp.crankedutils.utils.CC;
import me.mattstudios.mf.annotations.Alias;
import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.annotations.Permission;
import me.mattstudios.mf.base.CommandBase;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;

@Command("cbc")
@Alias({"abc"})
public class BroadcastCommand extends CommandBase {

    @Default
    @Permission("cranked.admin")
    public void broadcastCommand(final CommandSender commandSender, String[] messages) {
        Bukkit.broadcastMessage("");
        Bukkit.broadcastMessage(CC.translate("&c&lAlert &8➥ &c" + String.join(" ", messages)));
        Bukkit.broadcastMessage("");

    }
}
