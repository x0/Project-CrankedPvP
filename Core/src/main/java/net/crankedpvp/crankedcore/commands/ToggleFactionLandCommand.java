package net.crankedpvp.crankedcore.commands;

import me.mattstudios.mf.annotations.Alias;
import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedcore.CrankedCore;
import net.crankedpvp.crankedcore.data.CrankedUser;
import net.crankedpvp.crankedcore.language.Language;
import net.crankedpvp.crankedutils.CrankedUtils;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Command("togglefactionland")
@Alias("togglefactionlandtitle")
public class ToggleFactionLandCommand extends CommandBase {
    @Default
    public void toggle(CommandSender sender) {
        CrankedUser user = CrankedCore.getInstance().getCrankedUserManager().getCrankedUser(((Player)sender).getUniqueId());
        if (user.isFactionLandTitleEnabled()) {
            user.setFactionLandTitleEnabled(false);
            Language.DISABLED_FAC_TITLE.send(sender);
        } else {
            user.setFactionLandTitleEnabled(true);
            Language.ENABLED_FAC_TITLE.send(sender);
        }
    }
}
