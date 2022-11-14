package net.crankedpvp.crankedcore.commands;

import com.massivecraft.factions.util.CC;
import me.mattstudios.mf.annotations.Alias;
import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.annotations.Permission;
import me.mattstudios.mf.base.CommandBase;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;

@Command("discord")
@Alias({"discordlink", "disc"})
public class DiscordCommand extends CommandBase {

    @Default
    public void discordCommand(final CommandSender sender) {
        sender.sendMessage("");
        sender.sendMessage(CC.translate("&c&lCranked&f&lPvP &c&lDiscord"));
        sender.sendMessage(CC.translate("&f&ndiscord.gg/crankedpvp"));
        sender.sendMessage(CC.translate("&7Click to join the CrankedPvP Discord!"));
        sender.sendMessage("");

    }
}
