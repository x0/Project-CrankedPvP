package net.crankedpvp.crankedcore.commands;

import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.annotations.WrongUsage;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedcore.CrankedCore;
import net.crankedpvp.crankedcore.language.Language;
import org.bukkit.Sound;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Command("invsee")
public class InvseeCommand extends CommandBase {

    private final CrankedCore plugin;
    public InvseeCommand(CrankedCore plugin) {
        this.plugin = plugin;
    }

    @Default
    @WrongUsage("&cYou must invsee another player")
    public void defaultCommand(CommandSender commandSender, Player player) {
        if(player.getName().equals(commandSender.getName())) {
            Player sender = (Player)commandSender;
            Language.CANNOT_INVSEE_YOURSELF.send(sender);
            sender.playSound(sender.getLocation(), Sound.ANVIL_LAND, 2.0F, 2.0F);
            //TODO: finish this
            return;
        }
    }

}
