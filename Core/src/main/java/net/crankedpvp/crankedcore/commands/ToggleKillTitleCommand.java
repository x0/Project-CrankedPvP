package net.crankedpvp.crankedcore.commands;

import me.mattstudios.mf.annotations.Alias;
import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedcore.CrankedCore;
import net.crankedpvp.crankedcore.data.CrankedUser;
import net.crankedpvp.crankedcore.language.Language;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Command("togglekilltitle")
public class ToggleKillTitleCommand extends CommandBase {
    @Default
    public void toggle(CommandSender sender) {
        CrankedUser user = CrankedCore.getInstance().getCrankedUserManager().getCrankedUser(((Player)sender).getUniqueId());
        if (user.isKillTitleEnabled()) {
            user.setKillTitleEnabled(false);
            Language.DISABLED_KILL_TITLE.send(sender);
        } else {
            user.setKillTitleEnabled(true);
            Language.ENABLED_KILL_TITLE.send(sender);
        }
    }
}
