package net.crankedpvp.crankedenchants.commands;

import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedenchants.CrankedEnchants;
import net.crankedpvp.crankedenchants.gkits.Gkit;
import net.crankedpvp.crankedenchants.gkits.users.User;
import net.crankedpvp.crankedenchants.gkits.users.UserManager;
import net.crankedpvp.crankedenchants.inventories.GkitsUI;
import net.crankedpvp.crankedenchants.language.Language;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.TimeUtils;
import org.bukkit.Sound;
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

    @SubCommand("gem")
    @Permission("cranked.admin")
    public void gemCommand(final Player player, @Completion("#gkits") final Gkit gkit) {
        player.getInventory().addItem(gkit.getGkitGem());
        player.sendMessage(CC.translate("&d&lGkits &8➥ &7You have received a &f" + gkit.getName() + " &7/gkit gem"));
        player.playSound(player.getLocation(), Sound.CHICKEN_EGG_POP, 2.0F, 2.0F);
    }

}
