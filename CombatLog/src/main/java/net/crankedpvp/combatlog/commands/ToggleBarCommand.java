package net.crankedpvp.combatlog.commands;

import me.mattstudios.mf.annotations.Alias;
import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.combatlog.language.Language;
import net.crankedpvp.crankedcore.CrankedCore;
import net.crankedpvp.crankedcore.data.CrankedUser;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Command("combattagtimer")
@Alias({"togglecombattag", "togglecombattagtimer"})
public class ToggleBarCommand extends CommandBase {
    @Default
    public void toggle(CommandSender sender) {
        CrankedUser user = CrankedCore.getInstance().getCrankedUserManager().getCrankedUser(((Player)sender).getUniqueId());
        if (user.isCombatTagTimerEnabled()) {
            user.setCombatTagTimerEnabled(false);
            Language.DISABLED_TIMER.send(sender);
        } else {
            user.setCombatTagTimerEnabled(true);
            Language.ENABLED_TIMER.send(sender);
      }
    }
}
