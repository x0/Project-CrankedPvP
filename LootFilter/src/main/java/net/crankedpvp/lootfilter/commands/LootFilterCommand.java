package net.crankedpvp.lootfilter.commands;


import me.mattstudios.mf.annotations.Alias;
import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.lootfilter.guis.LootFilterMainGUI;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;


@Command("lootfilter")
@Alias({"lootft","lootfilters", "ftloot"})
public class LootFilterCommand extends CommandBase {
    @Default
    public void defaultCommand(CommandSender commandSender) {
        Player player = (Player) commandSender;
        LootFilterMainGUI lootFilterMainGUI = new LootFilterMainGUI(player.getUniqueId());
        lootFilterMainGUI.getLootFilterMainGUI().open(player.getPlayer());
    }
}
