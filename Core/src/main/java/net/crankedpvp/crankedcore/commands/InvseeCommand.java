package net.crankedpvp.crankedcore.commands;

import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.annotations.WrongUsage;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedcore.CrankedCore;
import net.crankedpvp.crankedcore.language.Language;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.Objects;

@Command("invsee")
public class InvseeCommand extends CommandBase {

    private final CrankedCore plugin;
    public InvseeCommand(CrankedCore plugin) {
        this.plugin = plugin;
    }

    @Default
    @WrongUsage("&cYou must invsee another player")
    public void defaultCommand(CommandSender commandSender, Player player) {
        if(Objects.equals(player.getName(), commandSender.getName())) {
            Language.CANNOT_INVSEE_YOURSELF.send(player);
        }
    }

}
