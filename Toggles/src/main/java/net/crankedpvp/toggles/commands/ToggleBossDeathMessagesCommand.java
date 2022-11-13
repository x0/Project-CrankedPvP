package net.crankedpvp.toggles.commands;

import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedcore.CrankedCore;
import net.crankedpvp.crankedcore.data.CrankedUser;
import net.crankedpvp.crankedcore.language.Language;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Command("togglebossdeath")
public class ToggleBossDeathMessagesCommand extends CommandBase {

    @Default
    public void toggle(CommandSender sender) {
        CrankedUser user = CrankedCore.getInstance().getCrankedUserManager().getCrankedUser(((Player)sender).getUniqueId());
        if (user.isBossDeathMessagesEnabled()) {
            user.setBossDeathMessagesEnabled(false);
            Language.DISABLED_BOSS_DEATH_MESSAGES.send(sender);
        } else {
            user.setBossDeathMessagesEnabled(true);
            Language.ENABLED_BOSS_DEATH_MESSAGES.send(sender);
        }
    }
}
