package net.crankedpvp.staritems.commands;

import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.PlayerUtils;
import net.crankedpvp.crankedutils.utils.SoundUtils;
import net.crankedpvp.staritems.StarItemsAPI;
import net.crankedpvp.staritems.StarItemsPlugin;
import net.crankedpvp.staritems.struct.StarItem;
import org.bukkit.Sound;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Command("csi")
@Alias("crankedstaritems")
public class StarItemsAdminCommand extends CommandBase {

    private StarItemsPlugin plugin;
    public StarItemsAdminCommand(StarItemsPlugin plugin) {
        this.plugin = plugin;
    }

    @Default
    @Permission("cranked.admin")
    public void defaultCommand(final CommandSender commandSender) {
        sendHelp(commandSender);
    }

    @SubCommand("help")
    @Permission("cranked.admin")
    public void helpCommand(final CommandSender commandSender) {
        sendHelp(commandSender);
    }

    @SubCommand("give")
    @Permission("cranked.admin")
    public void giveCommand(final CommandSender commandSender, @Completion("#staritems") String staritem, @Optional @Completion("#players") Player player) {
        if(player == null) {
            if(!(commandSender instanceof Player)) {
                commandSender.sendMessage(CC.translate("&cUsage: /csi give <staritem> [player]"));
                return;
            }
            player = (Player)commandSender;
        }

        if(!this.plugin.getStarItemManager().isStarItem(staritem)) {
            commandSender.sendMessage(CC.translate(StarItemsPlugin.prefix + "&cThis is not a registered star item"));
            SoundUtils.tryPlayErrorSound(commandSender);
            return;
        }

        StarItem starItem = this.plugin.getStarItemManager().getStarItemFromID(staritem);
        PlayerUtils.giveOrDropProtectedItem(player, starItem.buildItem(), 15);
        player.sendMessage(CC.translate(StarItemsPlugin.prefix + "&aYou have received a " + starItem.getDisplayName() + " &afrom " + commandSender.getName()));
        player.playSound(player.getLocation(), Sound.CHICKEN_EGG_POP, 2.0F, 2.0F);
    }

    private void sendHelp(final CommandSender commandSender) {
        commandSender.sendMessage(CC.translate(""));
        commandSender.sendMessage(CC.translate("&c&lStar Items"));
        commandSender.sendMessage(CC.translate("&c* &f/csi give <staritem> [player]"));
        commandSender.sendMessage(CC.translate("&c* &f/csi extractor [player]"));
        SoundUtils.playSoundIfPlayer(commandSender, Sound.LAVA_POP);
    }

    @SubCommand("debug")
    @Permission("cranked.admin")
    public void debugCommand(final CommandSender commandSender, @Optional @Completion("#players") Player player) {
        if(player == null) player = (Player) commandSender;
        player.updateInventory();
    }


    @SubCommand("extractor")
    @Permission("cranked.admin")
    public void extractorCommand(final CommandSender commandSender, @Optional @Completion("#players") Player player) {
        if(player == null) {
            if(commandSender instanceof Player) {
                player = (Player) commandSender;
            } else {
                commandSender.sendMessage("&cYou must choose a player to give the item to");
                return;
            }
        }

        player.getInventory().addItem(StarItemsAPI.starItemExtractor);
    }
}
