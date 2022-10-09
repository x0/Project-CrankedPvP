package net.crankedpvp.crankedcore.commands;

import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedcore.CrankedCore;
import net.crankedpvp.crankedcore.language.Language;
import net.crankedpvp.crankedcore.managers.StaffChatManager;
import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Command("staffchat")
@Alias("sc")
public class StaffChatCommand extends CommandBase {
    private final CrankedCore plugin;
    private final StaffChatManager staffChatManager;
    public StaffChatCommand(CrankedCore plugin) {
        this.plugin = plugin;
        this.staffChatManager = plugin.getStaffChatManager();
    }

    @Default
    @Permission("crankedcore.staffchat")
    public void defaultCommand(CommandSender sender, @Optional String[] message) {
        Player player = (Player) sender;
        if (!sender.hasPermission("crankedcore.staffchat")) {
            Language.NO_PERMISSION.send(sender);
            return;
        }
        StringBuilder text = new StringBuilder();
        for (String arg : message) {
            text.append(arg).append(" ");
        }
        if (text.toString().isEmpty()) {
            if (staffChatManager.getInStaffChat().contains(player)) {
                staffChatManager.getInStaffChat().remove(player);
                Language.STAFF_CHAT_LEAVE.send(player);
            } else {
                staffChatManager.getInStaffChat().add(player);
                Language.STAFF_CHAT_JOIN.send(player);
            }
            return;
        }
        staffChatManager.sendStaffMessage(player, text.toString());
    }
}
