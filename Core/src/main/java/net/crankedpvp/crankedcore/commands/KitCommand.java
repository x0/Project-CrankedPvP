package net.crankedpvp.crankedcore.commands;

import net.crankedpvp.crankedutils.utils.CC;
import me.mattstudios.mf.annotations.Alias;
import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.annotations.Optional;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedcore.CrankedCore;
import net.crankedpvp.crankedcore.data.CrankedUser;
import net.crankedpvp.crankedcore.guis.GlobalKitsGUI;
import net.crankedpvp.crankedcore.struct.kits.Kit;
import org.bukkit.entity.Player;

@Command("kit")
@Alias({"ekit", "kits", "ekits", "gkit"})
public class KitCommand extends CommandBase {
    @Default
    public void defaultCommand(final Player player, @Optional String kitName) {
        if(kitName == null) {
            GlobalKitsGUI globalKitsGUI = new GlobalKitsGUI(player);
            globalKitsGUI.getGui().open(player);
            return;
        }

        Kit kit = CrankedCore.getInstance().getKitManager().getFromCache(kitName);
        if(kit == null) {
            player.sendMessage(CC.translate("&cThat is not a valid kit name"));
            return;
        }

        if(!kit.hasAccess(player)) {
            player.sendMessage(CC.translate("&cYou do not have permission to access this kit"));
            return;
        }

        CrankedUser crankedUser = CrankedCore.getInstance().getCrankedUserManager().getCrankedUser(player.getUniqueId());

        if(crankedUser.hasCooldownOnKit(kit)) {
            player.sendMessage(CC.translate("&cYou are currently on coolkdown for this kit"));
            return;
        }

        crankedUser.newCooldownOnKit(kit);
        kit.supplyKit(player);
    }

}
