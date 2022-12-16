package net.crankedpvp.toggles.commands;

import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedcore.CrankedCore;
import net.crankedpvp.crankedcore.data.CrankedUser;
import net.crankedpvp.crankedutils.utils.CC;
import org.bukkit.entity.Player;

@Command("confirminventoryclear")
public class ToggleInventoryClearCommand extends CommandBase {

    @Default
    public void defaultCommand(final Player player) {
        CrankedUser crankedUser = CrankedCore.getInstance().getCrankedUserManager().getCrankedUser(player.getUniqueId());
        crankedUser.setCiConfirmEnabled(!crankedUser.isCiConfirmEnabled());
        String string = crankedUser.isCiConfirmEnabled() ? "&a&lENABLED" : "&c&lDISABLED";
        player.sendMessage(CC.translate("&e&lToggles &8➥ &7You have " + string + " &7clear inventory confirmation"));
    }
}
