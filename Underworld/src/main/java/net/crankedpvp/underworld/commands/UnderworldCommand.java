package net.crankedpvp.underworld.commands;

import me.mattstudios.mf.annotations.Alias;
import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.underworld.UnderworldPlugin;
import net.crankedpvp.underworld.inventories.players.UnderworldUI;
import org.bukkit.Sound;
import org.bukkit.entity.Player;

@Command("underworld")
@Alias({"uw", "underw", "worldunder"})
public class UnderworldCommand extends CommandBase {

    private final UnderworldPlugin plugin;
    public UnderworldCommand(UnderworldPlugin plugin) {
        this.plugin = plugin;
    }

    @Default
    public void defaultCommand(final Player player) {
        UnderworldUI underworldUI = new UnderworldUI(player);
        underworldUI.getTheInstanceOfTheGuiWhichMadeMeWantToKillMyself().open(player);
        player.playSound(player.getLocation(), Sound.CHEST_OPEN, 2.0F, 2.0F);
    }
}
