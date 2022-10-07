package net.crankedpvp.crankedcore.commands;

import me.mattstudios.mf.annotations.Alias;
import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedcore.guis.TogglesGUI;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Command("toggles")
@Alias({"toggle", "astrotoggle", "astrotoggles", "setting", "settings"})
public class TogglesCommand  extends CommandBase {
    @Default
    public void defaultCommand(CommandSender commandSender) {
        TogglesGUI togglesGUI = new TogglesGUI((Player) commandSender);
        togglesGUI.getToggleGUI().open((Player)commandSender);
    }
}
