package net.crankedpvp.crankedcore.commands;

import me.mattstudios.mf.annotations.Alias;
import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedcore.guis.GlobalKitsGUI;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Command("kit")
@Alias({"ekit", "kits", "ekits", "gkit"})
public class KitCommand extends CommandBase {
    @Default
    public void defaultCommand(final CommandSender commandSender) {
        Player player = (Player) commandSender;
        GlobalKitsGUI globalKitsGUI = new GlobalKitsGUI(player);
        globalKitsGUI.getGui().open(player);
    }

}
