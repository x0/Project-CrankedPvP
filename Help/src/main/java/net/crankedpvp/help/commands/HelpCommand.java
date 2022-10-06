package net.crankedpvp.help.commands;

import me.mattstudios.mf.annotations.Alias;
import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.help.HelpPlugin;
import net.crankedpvp.help.inventory.player.HelpInventory;
import org.bukkit.Sound;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Command("help")
@Alias("helpp")
public class HelpCommand extends CommandBase {

    private final HelpPlugin plugin;
    public HelpCommand(HelpPlugin plugin) {
        this.plugin = plugin;
    }

    @Default
    public void defaultCommand(final CommandSender commandSender) {
        Player player = (Player) commandSender;
        HelpInventory helpInventory = new HelpInventory(player);
        helpInventory.getHelpMenuInventory().open(player);
        player.playSound(player.getLocation(), Sound.CHEST_OPEN, 2.0F, 2.0F);

        if(player.hasPermission("cranked.admin")) {
            player.sendMessage(CC.translate("&e&lHelp &8➥ &eaYou can try..."));
            player.sendMessage(CC.translate(" &8-> &f/adminhelp"));
            player.sendMessage(CC.translate(" &8-> &f/adminitems"));
        }
    }
}
