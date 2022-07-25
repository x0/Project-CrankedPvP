package net.crankedpvp.crankedcore.commands;

import me.mattstudios.mf.annotations.Alias;
import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedcore.CrankedCore;
import net.crankedpvp.crankedcore.data.CrankedUser;
import net.crankedpvp.crankedcore.data.CrankedUserManager;
import net.crankedpvp.crankedcore.guis.ChatColorGUI;
import net.crankedpvp.crankedcore.language.Language;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Command("chatcolor")
@Alias({"cc"})
public class ChatColorCommand extends CommandBase {
    private final CrankedUserManager crankedUserManager;
    private final CrankedCore plugin;

    public ChatColorCommand(CrankedCore plugin) {
        this.plugin = plugin;
        this.crankedUserManager = plugin.getCrankedUserManager();
    }

    @Default
    public void defaultCommand(CommandSender sender) {
        Player player = (Player) sender;
        if(!player.hasPermission("astrocore.chatcolor")) {
            Language.NO_PERMISSION.send(sender);
            return;
        }

        CrankedUser crankedUser = crankedUserManager.getCrankedUser(player.getUniqueId());
        ChatColorGUI chatColorGUI = new ChatColorGUI(crankedUser);
        chatColorGUI.getChatColorGUI().open(player);

    }
}
