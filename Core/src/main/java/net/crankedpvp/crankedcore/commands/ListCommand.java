package net.crankedpvp.crankedcore.commands;


import me.mattstudios.mf.annotations.Alias;
import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Command("list")
@Alias({"elist", "playerlist", "plist"})
public class ListCommand extends CommandBase {
    @Default
    public void onDefault(CommandSender sender) {
        Player p = (Player) sender;
        p.sendMessage("");
        p.sendMessage(CC.translate("&c&lCranked&f&lPvP List &7[" + Bukkit.getOnlinePlayers().size() + "&7 Online]"));
        p.sendMessage("");
    }
}
