package net.crankedpvp.staritems.commands;

import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedutils.utils.Arrow;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.staritems.StarItemsAPI;
import net.crankedpvp.staritems.StarItemsPlugin;
import org.bukkit.Sound;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Command("goldenknife")
@Alias("gknife")
public class GoldenKnifeCommand extends CommandBase {

    private StarItemsPlugin plugin;
    public GoldenKnifeCommand(StarItemsPlugin plugin) {
        this.plugin = plugin;
    }

    @Default
    @Permission("cranked.admin")
    public void defaultCommand(final CommandSender commandSender, @Optional @Completion("#players") Player receiver) {
        if(receiver == null && commandSender instanceof Player) {
            receiver = (Player) commandSender;
        }
        assert receiver != null;
        receiver.getInventory().addItem(StarItemsAPI.buildGoldenKnife());
        receiver.sendMessage(CC.translate("&6&lStar Items &8" + Arrow.arrow() + " &7You have received the &6&lGolden Knife"));
        receiver.playSound(receiver.getLocation(), Sound.CHICKEN_EGG_POP, 2.0f, 2.0f);
    }



}
