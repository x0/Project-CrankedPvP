package net.crankedpvp.staff.commands;

import me.mattstudios.mf.annotations.Alias;
import me.mattstudios.mf.annotations.Command;
import me.mattstudios.mf.annotations.Default;
import me.mattstudios.mf.annotations.Permission;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedutils.utils.Arrow;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.staff.StaffPlugin;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

@Command("freeze")
@Alias({"crankedfreeze"})
public class FreezeCommand extends CommandBase {

    private StaffPlugin plugin;
    public FreezeCommand(StaffPlugin plugin) {
        this.plugin = plugin;
    }

    @Default
    @Permission("staff.freeze")
    public void defaultCommand(Player player, Player toFreeze) {
        if(this.plugin.getFreezeManager().getFrozenPlayers().containsKey(toFreeze)) {
            this.plugin.getFreezeManager().getFrozenPlayers().remove(toFreeze);
            player.sendMessage(CC.translate("&aYou have unfrozen " + toFreeze.getName()));
            return;
        }

        this.plugin.getFreezeManager().getFrozenPlayers().put(toFreeze, toFreeze.getLocation().clone());
        Bukkit.getOnlinePlayers().stream().filter(loopPlayer -> loopPlayer.hasPermission("staff.freeze")).forEach(loopPlayer -> loopPlayer.sendMessage(CC.translate("&b&lFreeze &8" + Arrow.arrow() + "&7The player &f" + toFreeze.getName() + " &7has been frozen by &f" + player.getName())));
    }
}