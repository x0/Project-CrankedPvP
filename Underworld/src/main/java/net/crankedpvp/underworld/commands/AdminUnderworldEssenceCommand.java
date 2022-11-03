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

    public AdminUnderworldEssenceCommand(UnderworldPlugin plugin) {
        this.underworldLevelManager = plugin.getUnderworldLevelManager();
        this.underworldPlayerManager = plugin.getUnderworldPlayerManager();
    }

    @Default
    @Permission("cranked.admin")
    public void onCommand(CommandSender sender) {

    }

    @SubCommand("add")
    public void onAddEssence(CommandSender sender, Integer amount, Player player) {
        UnderworldPlayer underworldPlayer = underworldPlayerManager.getOrCreate(player);
        underworldPlayer.addEssence(amount);
    }

    @SubCommand("remove")
    public void onRemoveEssence(CommandSender sender, Integer amount, Player player) {
        UnderworldPlayer underworldPlayer = underworldPlayerManager.getOrCreate(player);
        underworldPlayer.removeEssence(amount);
    }

    @SubCommand("reset")
    public void onResetEssence(CommandSender sender, Player player) {
        UnderworldPlayer underworldPlayer = underworldPlayerManager.getOrCreate(player);
        underworldPlayer.setEssence(0);
    }
}
