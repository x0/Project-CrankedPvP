package net.crankedpvp.toggles.commands;

import me.mattstudios.mf.annotations.Alias;
import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.toggles.inventory.TogglesGUI;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Command("toggles")
@Alias({"toggle", "setting", "settings"})
public class ToggleCommand  extends CommandBase {
    @Default
    public void defaultCommand(CommandSender commandSender) {
        TogglesGUI togglesGUI = new TogglesGUI((Player) commandSender);
        togglesGUI.getToggleGUI().open((Player)commandSender);
    }
}
