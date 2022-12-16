package net.crankedpvp.crankedcore.commands;

import net.crankedpvp.crankedutils.utils.CC;
import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedcore.CrankedCore;
import net.crankedpvp.crankedcore.managers.CommandBlockerManager;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Command("blockedcommand")
@Alias("blockcommand")
public class BlockCommandCommand extends CommandBase {
    private CrankedCore plugin;
    private CommandBlockerManager commandBlockerManager;

    public BlockCommandCommand(CrankedCore plugin) {
        this.plugin = plugin;
        this.commandBlockerManager = plugin.getCommandBlockerManager();
    }
    @Default
    @Permission("cranked.admin")
    public void onDefault(CommandSender sender) {
        Player player = (Player) sender;
        player.sendMessage(CC.translate("&c&lBlockedCommand Commands"));
        player.sendMessage(CC.translate("&c/blockedcommand add <command without />"));
        player.sendMessage(CC.translate("&c/blockedcommand remove <command without />"));
        player.sendMessage(CC.translate("&c/blockedcommand list"));
    }

    @SubCommand("add")
    @Permission("cranked.admin")
    public void addCommand(CommandSender sender, String command) {
        Player player = (Player) sender;
        commandBlockerManager.blockCommand(player, command);
        commandBlockerManager.saveCommands(plugin);

    }

    @SubCommand("remove")
    @Permission("cranked.admin")
    public void removeCommand(CommandSender sender, String command) {
        Player player = (Player) sender;
        commandBlockerManager.unBlockCommand(player, command);
        commandBlockerManager.saveCommands(plugin);
    }

    @SubCommand("list")
    @Permission("cranked.admin")
    public void listCommand(CommandSender sender) {
        Player player = (Player) sender;
        player.sendMessage(CC.translate("&c&lBlocked Commands List:"));
        for (String cmd : commandBlockerManager.getBlockedCommands()) {
            player.sendMessage(CC.Red + "/" + cmd);
        }
        player.sendMessage(CC.translate("&c "));

    }
}
