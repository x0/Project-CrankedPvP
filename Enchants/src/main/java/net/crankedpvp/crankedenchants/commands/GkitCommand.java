package net.crankedpvp.crankedenchants.commands;

import net.crankedpvp.crankedenchants.CrankedEnchants;
import net.crankedpvp.crankedenchants.gkits.Gkit;
import net.crankedpvp.crankedenchants.gkits.users.User;
import net.crankedpvp.crankedenchants.gkits.users.UserManager;
import net.crankedpvp.crankedenchants.inventories.GkitsUI;
import net.crankedpvp.crankedenchants.language.Language;
import net.crankedpvp.crankedutils.utils.TimeUtils;
import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Completion;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.annotations.Optional;
import me.mattstudios.mf.base.CommandBase;
import org.bukkit.entity.Player;

@Command("gkit")
public class GkitCommand extends CommandBase {

    private final UserManager userManager;

    public GkitCommand(CrankedEnchants plugin) {
        this.userManager = plugin.getUserManager();
    }

    @Default
    public void mainCommand(Player sender, @Optional @Completion("#gkits") Gkit gkit)  {
        if (gkit == null) {
            GkitsUI gkitsUI = new GkitsUI(sender);
            gkitsUI.getGkitsUI().open(sender);
            return;
        }

        if (!sender.hasPermission(gkit.getPermission())) {
            Language.KIT_NO_ACCESS.send(sender);
            return;
        }

        User user = this.userManager.getUserOrCreate(sender.getUniqueId());

        if (user.hasCooldownOnKit(gkit)) {
            Language.KIT_COOLDOWN.send(sender, string -> string.replace(
                    "{time}", TimeUtils.formatSeconds(user.getSecondsTillKitAvailable(gkit))));
            return;
        }

        gkit.supplyKit(sender);
        user.newCooldownOnKit(gkit);
        Language.KIT_RECEIVED.send(sender, str -> str.replace("{gkit}", gkit.getName()));
    }
}
