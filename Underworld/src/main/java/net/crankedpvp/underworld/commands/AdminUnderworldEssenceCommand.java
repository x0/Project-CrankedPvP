package net.crankedpvp.underworld.commands;

import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.annotations.Permission;
import me.mattstudios.mf.annotations.SubCommand;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.underworld.UnderworldPlugin;
import net.crankedpvp.underworld.struct.levels.UnderworldLevelManager;
import net.crankedpvp.underworld.struct.player.UnderworldPlayer;
import net.crankedpvp.underworld.struct.player.UnderworldPlayerManager;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Command("cue")
public class AdminUnderworldEssenceCommand extends CommandBase {

    private final UnderworldLevelManager underworldLevelManager;
    private final UnderworldPlayerManager underworldPlayerManager;

    public AdminUnderworldEssenceCommand(final UnderworldPlugin plugin) {
        this.underworldLevelManager = plugin.getUnderworldLevelManager();
        this.underworldPlayerManager = plugin.getUnderworldPlayerManager();
    }

    @Default
    @Permission("cranked.admin")
    public void onCommand(final CommandSender sender) {

    }

    @SubCommand("add")
    @Permission("cranked.admin")
    public void onAddEssence(final CommandSender sender, final Integer amount, final Player player) {
        UnderworldPlayer underworldPlayer = underworldPlayerManager.getOrCreate(player);
        underworldPlayer.addEssence(amount);
    }

    @SubCommand("remove")
    @Permission("cranked.admin")
    public void onRemoveEssence(final CommandSender sender, final Integer amount, final Player player) {
        UnderworldPlayer underworldPlayer = underworldPlayerManager.getOrCreate(player);
        underworldPlayer.removeEssence(amount);
    }

    @SubCommand("reset")
    @Permission("cranked.admin")
    public void onResetEssence(final CommandSender sender, final Player player) {
        UnderworldPlayer underworldPlayer = underworldPlayerManager.getOrCreate(player);
        underworldPlayer.setEssence(0);
    }
}
